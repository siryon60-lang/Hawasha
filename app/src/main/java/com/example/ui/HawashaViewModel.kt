package com.example.ui

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class AdvisoryBooking(
    val id: String,
    val expertId: Int,
    val expertName: String,
    val date: String,
    val time: String,
    val note: String
)

data class ExpertReview(
    val id: String,
    val expertId: Int,
    val farmerName: String,
    val rating: Int,
    val comment: String,
    val timestamp: Long = System.currentTimeMillis()
)

data class JobProposal(
    val id: String,
    val jobId: String,
    val jobTitle: String,
    val applicantName: String,
    val applicantPhone: String,
    val proposedWage: String,
    val startDate: String,
    val proposalText: String,
    val selectedSkills: List<String>,
    val timestamp: Long = System.currentTimeMillis(),
    val experienceYears: Int = 2,
    val contactPreference: String = "WhatsApp",
    val status: String = "Pending",
    val cvFileName: String? = null,
    val cvFileUri: String? = null
)

class HawashaViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application, viewModelScope)
    private val repository = HawashaRepository(db.dao())

    // Bilingual Language State: "AR" or "EN"
    private val _language = MutableStateFlow("AR")
    val language: StateFlow<String> = _language.asStateFlow()

    fun toggleLanguage() {
        _language.value = if (_language.value == "AR") "EN" else "AR"
    }

    // Active Authentication Settings
    private val prefs = application.getSharedPreferences("hawasha_prefs", android.content.Context.MODE_PRIVATE)

    private val _currentUserId = MutableStateFlow("default_user")
    val currentUserId: StateFlow<String> = _currentUserId.asStateFlow()

    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    // Interactive Screen Route
    private val _currentRoute = MutableStateFlow("auth") // Default to onboarding/login
    val currentRoute: StateFlow<String> = _currentRoute.asStateFlow()

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    fun clearToast() {
        _toastMessage.value = null
    }

    // --- AGRICULTURAL WEATHER TRACKING ---
    private val _selectedWeatherRegion = MutableStateFlow("gezira")
    val selectedWeatherRegion: StateFlow<String> = _selectedWeatherRegion.asStateFlow()

    private val _weatherState = MutableStateFlow<RegionalWeather?>(null)
    val weatherState: StateFlow<RegionalWeather?> = _weatherState.asStateFlow()

    private val _aiWeatherAdvisory = MutableStateFlow("")
    val aiWeatherAdvisory: StateFlow<String> = _aiWeatherAdvisory.asStateFlow()

    private val _isLoadingWeatherAi = MutableStateFlow(false)
    val isLoadingWeatherAi: StateFlow<Boolean> = _isLoadingWeatherAi.asStateFlow()

    init {
        val savedUserId = prefs.getString("saved_user_id", null)
        val savedIsLoggedIn = prefs.getBoolean("is_logged_in", false)
        if (savedUserId != null && savedIsLoggedIn) {
            _currentUserId.value = savedUserId
            _isLoggedIn.value = true
            _currentRoute.value = "home"
        } else {
            _currentRoute.value = "auth"
        }
        loadWeatherForActiveRegion()
    }

    fun navigateTo(route: String) {
        val protectedRoutes = setOf("post_ad", "checkout", "chat_expert", "billing_success", "owner_admin_portal")
        if (route in protectedRoutes && !userProgress.value.isRegistered) {
            val isAr = _language.value == "AR"
            _toastMessage.value = if (isAr) {
                "الرجاء تسجيل الدخول إلى التطبيق للاستفادة من خدماته"
            } else {
                "Please sign in to the app to benefit from its services"
            }
            _currentRoute.value = "auth"
            return
        }
        _currentRoute.value = route
    }

    // Room State flows
    val listings: StateFlow<List<Listing>> = repository.allListings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val serviceRequests: StateFlow<List<ServiceRequest>> = repository.allServiceRequests
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val experts: StateFlow<List<Expert>> = repository.allExperts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Expert reviews list with real preloaded reviews
    private val _expertReviews = MutableStateFlow<List<ExpertReview>>(listOf(
        ExpertReview("r1_1", 1, "Mubarak Ahmed", 5, "Excellent technical advice. Saved us from wrong fertilizer ratios!", System.currentTimeMillis() - 86400000 * 3),
        ExpertReview("r1_2", 1, "مبارك أحمد (الجزيرة)", 5, "استشارة ممتازة جداً ووفرت علينا ميزانية شراء الأسمدة الخاطئة!", System.currentTimeMillis() - 86400000 * 3),
        ExpertReview("r1_3", 1, "Yousif (Ad Damer)", 4, "Very clear diagnosis for our sheep vaccinations.", System.currentTimeMillis() - 86400000 * 5),
        ExpertReview("r1_4", 1, "يوسف (الدامر)", 4, "تشخيص واضح جداً لتحصينات الماشية والخراف.", System.currentTimeMillis() - 86400000 * 5),
        ExpertReview("r2_1", 2, "Abdelgadir (Kassala)", 5, "Unbelievable depth of knowledge regarding plant parasites and control.", System.currentTimeMillis() - 86400000 * 2),
        ExpertReview("r2_2", 2, "عبد القادر (كسلا)", 5, "معرفة عميقة جداً بأمراض النباتات وطرق مكافحة الآفات الزراعية.", System.currentTimeMillis() - 86400000 * 2),
        ExpertReview("r2_3", 2, "Fatima Ibrahim", 4, "Detailed soil recommendation, though we had to wait slightly for a slot.", System.currentTimeMillis() - 86400000 * 1),
        ExpertReview("r2_4", 2, "فاطمة إبراهيم", 4, "أوصت بخطة تغذية جيدة للتربة على الرغم من أننا انتظرنا قليلاً.", System.currentTimeMillis() - 86400000 * 1),
        ExpertReview("r3_1", 3, "Haroun Al-Amin", 5, "His solar-powered irrigation design saved our fuel diesel cost!", System.currentTimeMillis() - 86400000 * 4),
        ExpertReview("r3_2", 3, "هارون الأمين", 5, "تصميم شبكة الري بالطاقة الشمسية خفض تكلفة وقود الديزل بشكل مذهل!", System.currentTimeMillis() - 86400000 * 4)
    ))
    val expertReviews: StateFlow<List<ExpertReview>> = _expertReviews.asStateFlow()

    val messages: StateFlow<List<Message>> = repository.allMessages
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val userProgress: StateFlow<UserProgress> = _currentUserId
        .flatMapLatest { userId ->
            repository.getUserProgressFlow(userId).map { progress ->
                progress ?: UserProgress(userId = userId)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserProgress())

    // Market search/filter states
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    fun updateSelectedCategory(category: String) {
        _selectedCategory.value = category
    }

    // Market sorting and region filtering states
    private val _selectedRegion = MutableStateFlow("All")
    val selectedRegion: StateFlow<String> = _selectedRegion.asStateFlow()

    fun updateSelectedRegion(region: String) {
        _selectedRegion.value = region
    }

    private val _selectedSort = MutableStateFlow("tier_desc") // tier_desc, price_asc, price_desc, newest
    val selectedSort: StateFlow<String> = _selectedSort.asStateFlow()

    fun updateSelectedSort(sort: String) {
        _selectedSort.value = sort
    }

    private val _minPriceFilter = MutableStateFlow<Double?>(null)
    val minPriceFilter: StateFlow<Double?> = _minPriceFilter.asStateFlow()

    private val _maxPriceFilter = MutableStateFlow<Double?>(null)
    val maxPriceFilter: StateFlow<Double?> = _maxPriceFilter.asStateFlow()

    fun updatePriceFilters(minPrice: Double?, maxPrice: Double?) {
        _minPriceFilter.value = minPrice
        _maxPriceFilter.value = maxPrice
    }

    // Post Ad Form Temporary State
    val tempTitle = MutableStateFlow("")
    val tempPrice = MutableStateFlow("")
    val tempCategory = MutableStateFlow("crops")
    val tempLocation = MutableStateFlow("Khartoum | الخرطوم")
    val tempPhone = MutableStateFlow("")
    val tempDescription = MutableStateFlow("")
    val tempPromotionalTier = MutableStateFlow("FREE") // FREE, SILVER, GOLD
    val tempImageUrl = MutableStateFlow("")

    fun clearAdForm() {
        tempTitle.value = ""
        tempPrice.value = ""
        tempCategory.value = "crops"
        tempLocation.value = "Khartoum | الخرطوم"
        tempPhone.value = ""
        tempDescription.value = ""
        tempPromotionalTier.value = "FREE"
        tempImageUrl.value = ""
    }

    // Chat Advisor Configuration
    private val _activeExpert = MutableStateFlow<Expert?>(null)
    val activeExpert: StateFlow<Expert?> = _activeExpert.asStateFlow()

    private val _chatInput = MutableStateFlow("")
    val chatInput: StateFlow<String> = _chatInput.asStateFlow()

    fun updateChatInput(text: String) {
        _chatInput.value = text
    }

    private val _isLoadingChat = MutableStateFlow(false)
    val isLoadingChat: StateFlow<Boolean> = _isLoadingChat.asStateFlow()

    fun startConsultation(expert: Expert) {
        runIfRegisteredOrAuth {
            _activeExpert.value = expert
            viewModelScope.launch(Dispatchers.IO) {
                repository.clearMessages()
                // Add initial welcome message
                val welcomeTextAr = "مرحباً بك! أنا ${expert.nameAr}، أخصائي في ${expert.specialtyAr}، كيف يمكنني مساعدتك اليوم في مشروعك الزراعي؟"
                val welcomeTextEn = "Hello! I am ${expert.nameEn}, specialist in ${expert.specialtyEn}. How can I assist your farming scheme today?"
                repository.addMessage(
                    Message(
                        sender = "AI",
                        text = if (_language.value == "AR") welcomeTextAr else welcomeTextEn
                    )
                )
            }
            navigateTo("chat_expert")
        }
    }

    fun sendMessage() {
        val text = _chatInput.value.trim()
        val expert = _activeExpert.value ?: return
        if (text.isEmpty()) return

        _chatInput.value = ""
        _isLoadingChat.value = true

        viewModelScope.launch(Dispatchers.IO) {
            // Save User message
            repository.addMessage(Message(sender = "USER", text = text))

            // Get maps grounded response from Gemini REST API
            val aiResponse = GeminiService.getAdvisoryResponse(text, expert.nameEn, expert.specialtyEn)

            // Save AI reply
            repository.addMessage(Message(sender = "AI", text = aiResponse))
            _isLoadingChat.value = false
        }
    }

    fun submitExpertReview(expertId: Int, rating: Int, comment: String, farmerName: String) {
        val newReview = ExpertReview(
            id = "rev_${System.currentTimeMillis()}",
            expertId = expertId,
            farmerName = farmerName.ifBlank { "Anonymous Farmer | مزارع مجهول" },
            rating = rating,
            comment = comment
        )
        _expertReviews.value = _expertReviews.value + newReview

        viewModelScope.launch(Dispatchers.IO) {
            val expertList = experts.value
            val currentExpert = expertList.find { it.id == expertId } ?: return@launch
            
            val expertReviewsList = _expertReviews.value.filter { it.expertId == expertId }
            val totalStars = expertReviewsList.map { it.rating }.sum()
            val newAvg = if (expertReviewsList.isNotEmpty()) {
                totalStars.toDouble() / expertReviewsList.size
            } else {
                rating.toDouble()
            }
            
            val roundedRating = Math.round(newAvg * 10.0) / 10.0
            val updatedExpert = currentExpert.copy(rating = roundedRating)
            repository.insertExperts(listOf(updatedExpert))
        }
    }

    // --- DIRECT SELLER / SERVICE PROVIDER CHATS ---
    private val _activeChatPartnerPhone = MutableStateFlow<String?>(null)
    val activeChatPartnerPhone = _activeChatPartnerPhone.asStateFlow()

    private val _activeChatPartnerName = MutableStateFlow<String?>(null)
    val activeChatPartnerName = _activeChatPartnerName.asStateFlow()

    fun setActiveChat(phone: String?, name: String?) {
        _activeChatPartnerPhone.value = phone
        _activeChatPartnerName.value = name
    }

    val directMessages: StateFlow<List<DirectMessage>> = repository.allDirectMessages
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun sendDirectMessage(partnerName: String, partnerPhone: String, text: String, attachmentUri: String? = null, attachmentType: String? = null) {
        if (text.trim().isEmpty() && attachmentUri == null) return
        viewModelScope.launch(Dispatchers.IO) {
            val userMsg = DirectMessage(
                chatPartnerName = partnerName,
                chatPartnerPhone = partnerPhone,
                sender = "FARMER",
                text = text,
                attachmentUri = attachmentUri,
                attachmentType = attachmentType
            )
            repository.insertDirectMessage(userMsg)

            // Simulate automatic interactive response after realistic delay
            kotlinx.coroutines.delay(2000)

            val replyText = when {
                attachmentType == "IMAGE" -> {
                    "This is a very helpful photo! It clearly shows the product/field condition. Let's arrange a direct call now. | هذه الصورة مفيدة للغاية وموضحة لحالة المنتج/المحصول بالكامل! دعنا نتصل الآن لتنسيق الصفقة."
                }
                attachmentType == "LOCATION" -> {
                    "Thank you for sharing your farm location. I can finalize shipping/delivery charges and travel routes based on this. | شكراً جزيلاً لمشاركة موقع مزرعتك بالتحديد. هذا يسهل علينا حساب تكاليف الشحن وخطوط السير والنقل بدقة."
                }
                attachmentType == "DOCUMENT" -> {
                    "I received the file/document (certificate). I am reviewing these technical specs and reports right away! | لقد استلمت الملف/المستند المرفق. أقوم الآن بمراجعة التفاصيل والمواصفات الفنية للرد عليك بدقة."
                }
                partnerName.contains("Babiker", ignoreCase = true) || text.contains("tractor", ignoreCase = true) || text.contains("جرار", ignoreCase = true) -> {
                    "Fantastic! I have noted your requirements. Let's schedule a call to finalize delivery. | ممتاز جداً! لقد قمت بتدوين طلبك. دعنا ننسق مكالمة هاتفية سريعة لتأكيد بقية التفاصيل اللوجستية وتوصيل الجرار."
                }
                partnerName.contains("Tahir", ignoreCase = true) || text.contains("cow", ignoreCase = true) || text.contains("بقر", ignoreCase = true) -> {
                    "Good choice! The herd is available for inspection anytime this week. | اختيار موفق يا أخي! أبقار الهجين صحية للغاية ويمكنك الحضور لمعاينتها ميدانياً في شندي أي يوم هذا الأسبوع."
                }
                text.contains("price", ignoreCase = true) || text.contains("discount", ignoreCase = true) || text.contains("سعر", ignoreCase = true) || text.contains("خصم", ignoreCase = true) -> {
                    "I am open to reasonable offers for bulk orders. What is your budget? | الأسعار مرنة وفيها تهاود لطلبيات الجملة والمزارعين الجادين. كم الميزانية المقدرة لديك؟"
                }
                else -> {
                    "Peace be upon you! Thank you for contacting me. I am currently in the field but will call you soon to arrange the details. | السلام عليكم ورحمة الله! شكراً لتواصلك واهتمامك. أنا متواجد في الحقل حالياً وسأتصل بك قريباً لترتيب بقية الإجراءات."
                }
            }

            val partnerMsg = DirectMessage(
                chatPartnerName = partnerName,
                chatPartnerPhone = partnerPhone,
                sender = "PARTNER",
                text = replyText
            )
            repository.insertDirectMessage(partnerMsg)
        }
    }

    fun deleteDirectChat(partnerPhone: String) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteDirectChat(partnerPhone)
        }
    }

    // --- ENHANCED CONSULTANT FEATURES ---
    private val _bookings = MutableStateFlow<List<AdvisoryBooking>>(emptyList())
    val bookings: StateFlow<List<AdvisoryBooking>> = _bookings.asStateFlow()

    private val _submittedProposals = MutableStateFlow<List<JobProposal>>(
        listOf(
            JobProposal(
                id = "prop_1",
                jobId = "j1",
                jobTitle = "Irrigation Operator Supervisor | مشرف ري حقول",
                applicantName = "Al-Tayeb Mubarak",
                applicantPhone = "+249 912 111 222",
                proposedWage = "150,000 SDG/month",
                startDate = "Immediate (fouri) | فوري",
                proposalText = "I have 6 years of experience managing Gezira Scheme canals, gates and water level regulation. Willing to assist night shifts as required.",
                selectedSkills = listOf("Irrigation", "Weed clearing", "Tractor"),
                experienceYears = 6,
                contactPreference = "WhatsApp",
                status = "Shortlisted"
            ),
            JobProposal(
                id = "prop_2",
                jobId = "j3",
                jobTitle = "Harvest Machinery Driver | سائق حاصدات زراعية",
                applicantName = "Osman Hamad",
                applicantPhone = "+249 924 333 444",
                proposedWage = "8,000 SDG/day",
                startDate = "Within 3 days | خلال ٣ أيام",
                proposalText = "Licensed heavy machinery operator. Specializing in sorghum harvesting machines. Highly meticulous and careful about crop damage.",
                selectedSkills = listOf("Harvesting", "Machinery operator", "Equipment maintenance"),
                experienceYears = 4,
                contactPreference = "Direct Call | مكالمة هاتفية",
                status = "Pending"
            )
        )
    )
    val submittedProposals: StateFlow<List<JobProposal>> = _submittedProposals.asStateFlow()

    fun submitJobProposal(
        jobId: String,
        jobTitle: String,
        applicantName: String,
        applicantPhone: String,
        proposedWage: String,
        startDate: String,
        proposalText: String,
        selectedSkills: List<String>,
        experienceYears: Int,
        contactPreference: String,
        cvFileName: String? = null,
        cvFileUri: String? = null
    ) {
        runIfRegisteredOrAuth {
            val newProposal = JobProposal(
                id = "prop_${System.currentTimeMillis()}",
                jobId = jobId,
                jobTitle = jobTitle,
                applicantName = applicantName,
                applicantPhone = applicantPhone,
                proposedWage = proposedWage,
                startDate = startDate,
                proposalText = proposalText,
                selectedSkills = selectedSkills,
                experienceYears = experienceYears,
                contactPreference = contactPreference,
                status = "Pending",
                cvFileName = cvFileName,
                cvFileUri = cvFileUri
            )
            _submittedProposals.value = _submittedProposals.value + newProposal
            applyForJob(jobId)
        }
    }

    fun updateJobProposal(
        proposalId: String,
        proposedWage: String,
        startDate: String,
        proposalText: String,
        selectedSkills: List<String>,
        experienceYears: Int,
        contactPreference: String,
        cvFileName: String? = null,
        cvFileUri: String? = null
    ) {
        runIfRegisteredOrAuth {
            _submittedProposals.value = _submittedProposals.value.map {
                if (it.id == proposalId) {
                    it.copy(
                        proposedWage = proposedWage,
                        startDate = startDate,
                        proposalText = proposalText,
                        selectedSkills = selectedSkills,
                        experienceYears = experienceYears,
                        contactPreference = contactPreference,
                        cvFileName = cvFileName,
                        cvFileUri = cvFileUri
                    )
                } else {
                    it
                }
            }
        }
    }

    fun retractJobProposal(proposalId: String) {
        _submittedProposals.value = _submittedProposals.value.filter { it.id != proposalId }
    }

    private val _isInVirtualCall = MutableStateFlow(false)
    val isInVirtualCall: StateFlow<Boolean> = _isInVirtualCall.asStateFlow()

    private val _callDurationSeconds = MutableStateFlow(0)
    val callDurationSeconds: StateFlow<Int> = _callDurationSeconds.asStateFlow()

    private val _lastCallResponseText = MutableStateFlow("")
    val lastCallResponseText: StateFlow<String> = _lastCallResponseText.asStateFlow()

    private val _isCallMuted = MutableStateFlow(false)
    val isCallMuted: StateFlow<Boolean> = _isCallMuted.asStateFlow()

    private val _isSpeakerActive = MutableStateFlow(true)
    val isSpeakerActive: StateFlow<Boolean> = _isSpeakerActive.asStateFlow()

    fun bookAppointment(expert: Expert, date: String, time: String, note: String) {
        runIfRegisteredOrAuth {
            val newBooking = AdvisoryBooking(
                id = java.util.UUID.randomUUID().toString(),
                expertId = expert.id,
                expertName = if (_language.value == "AR") expert.nameAr else expert.nameEn,
                date = date,
                time = time,
                note = note
            )
            _bookings.value = _bookings.value + newBooking
        }
    }

    fun startVirtualCall(expert: Expert) {
        _isInVirtualCall.value = true
        _callDurationSeconds.value = 0
        _isCallMuted.value = false
        _isSpeakerActive.value = true
        _lastCallResponseText.value = if (_language.value == "AR") {
            "مرحباً بك! أنا ${expert.nameAr} متصل حالياً للإرشاد الهاتفي. تفضل بطرح مشكلتك بوضوح وسأقوم بدراسة إحداثيات مزرعتك في السودان."
        } else {
            "Hello! This is ${expert.nameEn}. I am active and connected live on your consultant line. Please describe your irrigation or livestock query."
        }
    }

    fun endVirtualCall() {
        _isInVirtualCall.value = false
        _callDurationSeconds.value = 0
    }

    fun toggleCallMute() {
        _isCallMuted.value = !_isCallMuted.value
    }

    fun toggleSpeaker() {
        _isSpeakerActive.value = !_isSpeakerActive.value
    }

    fun updateCallDuration(seconds: Int) {
        _callDurationSeconds.value = seconds
    }

    fun triggerCallVoiceInteraction(prompt: String, expert: Expert) {
        viewModelScope.launch {
            _lastCallResponseText.value = if (_language.value == "AR") "جاري التحليل والرد الصوتي..." else "Analyzing inquiry and voicing guidelines..."
            val response = GeminiService.getAdvisoryResponse(prompt, expert.nameEn, expert.specialtyEn)
            _lastCallResponseText.value = response
        }
    }

    fun rateExpert(expertId: Int, newRatingValue: Double) {
        viewModelScope.launch(Dispatchers.IO) {
            val currentExperts = experts.value
            val existing = currentExperts.find { it.id == expertId }
            if (existing != null) {
                val averageRating = ((existing.rating * 4) + newRatingValue) / 5.0
                val roundedRating = Math.round(averageRating * 10.0) / 10.0
                val updated = existing.copy(rating = roundedRating)
                repository.insertExperts(listOf(updated))
            }
        }
    }

    // Billing & Ads Upgrade configuration
    private val _checkoutAdId = MutableStateFlow<Int?>(null)
    val checkoutAdId: StateFlow<Int?> = _checkoutAdId.asStateFlow()

    private val _checkoutTier = MutableStateFlow("GOLD")
    val checkoutTier: StateFlow<String> = _checkoutTier.asStateFlow()

    private val _checkoutPrice = MutableStateFlow(15000.0)
    val checkoutPrice: StateFlow<Double> = _checkoutPrice.asStateFlow()

    private val _checkoutAdTitle = MutableStateFlow("")
    val checkoutAdTitle: StateFlow<String> = _checkoutAdTitle.asStateFlow()

    fun initiateCheckoutForNewAd(title: String, price: Double, tier: String, adId: Int?) {
        _checkoutAdId.value = adId
        _checkoutTier.value = tier
        _checkoutAdTitle.value = title
        _checkoutPrice.value = when (tier) {
            "SILVER" -> 4500.0
            "GOLD" -> 8500.0
            else -> 0.0
        }
        navigateTo("checkout")
    }

    fun upgradeExistingAd(listing: Listing, tier: String) {
        _checkoutAdId.value = listing.id
        _checkoutTier.value = tier
        _checkoutAdTitle.value = listing.title
        _checkoutPrice.value = when (tier) {
            "SILVER" -> 4500.0
            "GOLD" -> 8500.0
            else -> 0.0
        }
        navigateTo("checkout")
    }

    fun saveSelectedImage(uri: android.net.Uri): String {
        return try {
            val context = getApplication<Application>().applicationContext
            val contentResolver = context.contentResolver
            val inputStream = contentResolver.openInputStream(uri) ?: return ""
            
            val imagesDir = java.io.File(context.filesDir, "hawasha_images")
            if (!imagesDir.exists()) {
                imagesDir.mkdirs()
            }
            val destinationFile = java.io.File(imagesDir, "img_${System.currentTimeMillis()}.jpg")
            val outputStream = java.io.FileOutputStream(destinationFile)
            
            val buffer = ByteArray(4096)
            var bytesRead: Int
            while (inputStream.read(buffer).also { bytesRead = it } != -1) {
                outputStream.write(buffer, 0, bytesRead)
            }
            outputStream.flush()
            outputStream.close()
            inputStream.close()
            
            destinationFile.absolutePath
        } catch (e: Exception) {
            e.printStackTrace()
            ""
        }
    }

    fun executePublishAd() {
        runIfRegisteredOrAuth {
            val title = tempTitle.value.trim()
            val priceStr = tempPrice.value.trim()
            val cat = tempCategory.value
            val loc = tempLocation.value
            val ph = tempPhone.value.trim()
            val desc = tempDescription.value.trim()
            val tier = tempPromotionalTier.value
            val inputImg = tempImageUrl.value

            if (title.isEmpty() || priceStr.isEmpty() || ph.isEmpty()) return@runIfRegisteredOrAuth

            val priceVal = priceStr.toDoubleOrNull() ?: 0.0

            viewModelScope.launch(Dispatchers.IO) {
                val randomId = (1000..99999).random()
            
                val finalImg = if (inputImg.isNotEmpty()) {
                    inputImg
                } else {
                    if (cat == "machinery") "tractor_john_deere" else if (cat == "livestock") "hybrid_cattle" else "tabat_sorghum"
                }

                val newListing = Listing(
                    id = randomId,
                    title = title,
                    description = desc,
                    price = priceVal,
                    category = cat,
                    location = loc,
                    promotionalTier = tier,
                    phone = ph,
                    ownerName = userProgress.value.username,
                    imageUrl = finalImg,
                    isApproved = false
                )
                repository.insertListing(newListing)

                if (tier == "SILVER" || tier == "GOLD") {
                    launch(Dispatchers.Main) {
                        initiateCheckoutForNewAd(title, priceVal, tier, randomId)
                    }
                } else {
                    launch(Dispatchers.Main) {
                        clearAdForm()
                        navigateTo("my_ads")
                    }
                }
            }
        }
    }

    fun completeCheckoutPayment() {
        val adId = _checkoutAdId.value
        val tier = _checkoutTier.value

        viewModelScope.launch(Dispatchers.IO) {
            if (adId != null) {
                // Find existing listing to upgrade tier in Room
                val currentListings = listings.value
                val existing = currentListings.find { it.id == adId }
                if (existing != null) {
                    repository.insertListing(existing.copy(promotionalTier = tier))
                }
            } else {
                // If it's a general account upgrade, upgrade User account tier!
                val currentProg = userProgress.value
                repository.saveUserProgress(currentProg.copy(accountTier = tier))
            }
            launch(Dispatchers.Main) {
                navigateTo("billing_success")
            }
        }
    }

    // --- Careers / Jobs Applying ---
    fun applyForJob(jobId: String) {
        runIfRegisteredOrAuth {
            viewModelScope.launch(Dispatchers.IO) {
                val currentProg = userProgress.value
                val list = currentProg.appliedJobs.split(",").filter { it.isNotEmpty() }.toMutableList()
                if (!list.contains(jobId)) {
                    list.add(jobId)
                    repository.saveUserProgress(currentProg.copy(appliedJobs = list.joinToString(",")))
                }
            }
        }
    }

    // --- Events Registration ---
    fun registerForEvent(eventId: String) {
        runIfRegisteredOrAuth {
            viewModelScope.launch(Dispatchers.IO) {
                val currentProg = userProgress.value
                val list = currentProg.appliedEvents.split(",").filter { it.isNotEmpty() }.toMutableList()
                if (!list.contains(eventId)) {
                    list.add(eventId)
                    repository.saveUserProgress(currentProg.copy(appliedEvents = list.joinToString(",")))
                }
            }
        }
    }

    fun deleteListAd(listing: Listing) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteListing(listing)
        }
    }

    fun updateListingDetails(id: Int, title: String, description: String, price: Double, category: String, location: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val currentListings = listings.value
            val existing = currentListings.find { it.id == id }
            if (existing != null) {
                val updated = existing.copy(
                    title = title,
                    description = description,
                    price = price,
                    category = category,
                    location = location
                )
                repository.insertListing(updated)
            }
        }
    }

    fun deactivateListing(listing: Listing) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertListing(listing.copy(promotionalTier = "INACTIVE"))
        }
    }

    fun reactivateListing(listing: Listing) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertListing(listing.copy(promotionalTier = "FREE"))
        }
    }

    // --- Application Owner / Consultant Admin Methods ---
    fun submitConsultantApplication(
        nameEn: String,
        nameAr: String,
        specialtyEn: String,
        specialtyAr: String,
        bioEn: String,
        bioAr: String,
        locationEn: String,
        locationAr: String,
        experienceYears: Int,
        avatar: String = "dr_ahmed",
        asApprovedByOwner: Boolean = false
    ) {
        runIfRegisteredOrAuth {
            viewModelScope.launch(Dispatchers.IO) {
                val randomId = (1000..99999).random()
                val newExpert = Expert(
                    id = randomId,
                    nameEn = nameEn,
                    nameAr = nameAr,
                    specialtyEn = specialtyEn,
                    specialtyAr = specialtyAr,
                    bioEn = bioEn,
                    bioAr = bioAr,
                    locationEn = locationEn,
                    locationAr = locationAr,
                    rating = 5.0,
                    experienceYears = experienceYears,
                    avatarDrawable = avatar,
                    isVerified = asApprovedByOwner,
                    isApproved = asApprovedByOwner
                )
                repository.insertExperts(listOf(newExpert))
            }
        }
    }

    fun approveExpert(expertId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val list = experts.value
            val match = list.find { it.id == expertId }
            if (match != null) {
                repository.insertExperts(listOf(match.copy(isApproved = true, isVerified = true)))
            }
        }
    }

    fun deleteExpert(expert: Expert) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteExpert(expert)
        }
    }

    fun approveListing(listingId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val list = listings.value
            val match = list.find { it.id == listingId }
            if (match != null) {
                repository.insertListing(match.copy(isApproved = true))
            }
        }
    }

    fun deleteCustomJob(jobId: String) {
        val updated = _customJobs.value.filter { it.id != jobId }
        _customJobs.value = updated
    }

    fun approveCustomJob(jobId: String) {
        val updated = _customJobs.value.map {
            if (it.id == jobId) it.copy(isApproved = true) else it
        }
        _customJobs.value = updated
    }

    fun deleteCustomEvent(eventId: String) {
        val updated = _customEvents.value.filter { it.id != eventId }
        _customEvents.value = updated
    }

    fun approveCustomEvent(eventId: String) {
        val updated = _customEvents.value.map {
            if (it.id == eventId) it.copy(isApproved = true) else it
        }
        _customEvents.value = updated
    }

    // --- Dynamic Jobs & Events Section ---
    private val _customJobs = MutableStateFlow<List<JobOpportunity>>(emptyList())
    val customJobs: StateFlow<List<JobOpportunity>> = _customJobs.asStateFlow()

    private val _customEvents = MutableStateFlow<List<CommunityEvent>>(emptyList())
    val customEvents: StateFlow<List<CommunityEvent>> = _customEvents.asStateFlow()

    val defaultJobs = listOf(
        JobOpportunity("j1", "Irrigation Operator Supervisor | مشرف ري حقول", "Nile Agri Production - Gezira scheme | الجزيرة", "Gezira"),
        JobOpportunity("j2", "Soil Health Quality Analyst | محلل خصوبة تربة", "Al Qadarif Seeds Lab - Al Qadarif | القضارف", "Al Qadarif"),
        JobOpportunity("j3", "Harvest Machinery Driver | سائق حاصدات زراعية", "Kassala Sugar Scheme - Kassala | كسلا", "Kassala"),
        JobOpportunity("j4", "Gum Arabic Harvester | جاني صمغ عربي", "North Kordofan Cooperative - El Obeid | الأبيض", "Kordofan"),
        JobOpportunity("j5", "Greenhouse Technology Manager | مدير بيوت محمية", "Khartoum Agritech Farms - Khartoum | الخرطوم", "Khartoum")
    )

    val defaultEvents = listOf(
        CommunityEvent("evt1", "Gezira Irrigation Workshop | ورشة الري بالجزيرة", "15 Oct - Al Jazirah scheme | مشروع الجزيرة", "Al Jazirah scheme", "WORKSHOP"),
        CommunityEvent("evt2", "Soil Pathology Seminar | ندوة خصوبة التربة", "20 Oct - Al Qadarif farmers complex", "Al Qadarif", "SEMINAR"),
        CommunityEvent("evt3", "Cattle Trade Mega Auction | مزاد الماشية السنوي الكبرى", "25 Oct - Omdurman Livestock Market", "Omdurman", "AUCTION"),
        CommunityEvent("evt4", "Sudan Gum Arabic Forum | منتدى الصمغ العربي السوداني", "28 Oct - El Obeid Farmers Cooperative", "El Obeid", "FORUM"),
        CommunityEvent("evt5", "Modern Drip Irrigation Training | تدريب الري بالتنقيط", "02 Nov - Khartoum North Agritech Field", "Khartoum", "TRAINING")
    )

    fun postNewJob(title: String, description: String, location: String, phone: String = "+249 912 345 678") {
        runIfRegisteredOrAuth {
            val newJob = JobOpportunity(
                id = "custom_j_${System.currentTimeMillis()}",
                title = title,
                description = description,
                location = location,
                phone = phone,
                isCustom = true,
                isApproved = false
            )
            _customJobs.value = _customJobs.value + newJob
        }
    }

    fun postNewEvent(title: String, description: String, dateLocation: String, type: String) {
        runIfRegisteredOrAuth {
            val newEvent = CommunityEvent(
                id = "custom_evt_${System.currentTimeMillis()}",
                title = title,
                description = description,
                dateLocation = dateLocation,
                type = type,
                isCustom = true,
                isApproved = false
            )
            _customEvents.value = _customEvents.value + newEvent
        }
    }

    // --- Authentication Flow State & Controllers ---
    val authPhoneInput = MutableStateFlow("")
    val authPasswordInput = MutableStateFlow("")
    val authUsernameInput = MutableStateFlow("")
    val authLocationInput = MutableStateFlow("Khartoum | الخرطوم")
    val authOtpInput = MutableStateFlow("")

    val authError = MutableStateFlow("")
    val isAuthLoading = MutableStateFlow(false)
    val activeOtpSentCode = MutableStateFlow<String?>(null) // Simulated SMS OTP payload

    fun clearAuthForm() {
        authPhoneInput.value = ""
        authPasswordInput.value = ""
        authUsernameInput.value = ""
        authLocationInput.value = "Khartoum | الخرطوم"
        authOtpInput.value = ""
        authError.value = ""
        isAuthLoading.value = false
        activeOtpSentCode.value = null
    }

    fun registerNewUser() {
        val phone = authPhoneInput.value.trim()
        val username = authUsernameInput.value.trim()
        val password = authPasswordInput.value.trim()

        if (phone.isEmpty()) {
            authError.value = if (_language.value == "AR") "الرجاء إدخال رقم الهاتف" else "Please enter your phone number"
            return
        }
        if (username.isEmpty()) {
            authError.value = if (_language.value == "AR") "الرجاء إدخال اسمك الكريم" else "Please enter your name"
            return
        }
        if (password.length < 4) {
            authError.value = if (_language.value == "AR") "يجب أن تكون كلمة المرور ٤ خانات على الأقل" else "Password must be at least 4 digits"
            return
        }

        isAuthLoading.value = true
        authError.value = ""

        viewModelScope.launch {
            val existing = repository.getUserProgressOnce(phone)
            isAuthLoading.value = false

            if (existing != null && existing.isRegistered) {
                authError.value = if (_language.value == "AR") "هذا الرقم مسجل مسبقاً! الرجاء تسجيل الدخول" else "Phone number already registered. Please sign in."
                return@launch
            }

            // Trigger a random 4-digit code to emulate a carrier SMS gateway
            val otpCode = (1111..9999).random().toString()
            activeOtpSentCode.value = otpCode
        }
    }

    fun confirmOtpAndRegister() {
        val enteredCode = authOtpInput.value.trim()
        val sentCode = activeOtpSentCode.value

        if (sentCode == null || enteredCode != sentCode) {
            authError.value = if (_language.value == "AR") "رمز التأكيد غير صحيح!" else "Incorrect entry code! Please try again."
            return
        }

        isAuthLoading.value = true
        viewModelScope.launch(Dispatchers.IO) {
            val phone = authPhoneInput.value.trim()
            val username = authUsernameInput.value.trim()
            val password = authPasswordInput.value.trim()
            val location = authLocationInput.value

            val newProfile = UserProgress(
                userId = phone,
                username = username,
                phone = phone,
                location = location,
                passwordHash = password,
                isRegistered = true,
                accountTier = "FREE"
            )

            repository.saveUserProgress(newProfile)

            prefs.edit()
                .putString("saved_user_id", phone)
                .putBoolean("is_logged_in", true)
                .apply()

            launch(Dispatchers.Main) {
                _currentUserId.value = phone
                _isLoggedIn.value = true
                isAuthLoading.value = false
                clearAuthForm()
                navigateTo("home")
            }
        }
    }

    fun loginWithPhone() {
        val phone = authPhoneInput.value.trim()
        val password = authPasswordInput.value.trim()

        if (phone.isEmpty()) {
            authError.value = if (_language.value == "AR") "الرجاء إدخال رقم الهاتف" else "Please enter your phone number"
            return
        }
        if (password.isEmpty()) {
            authError.value = if (_language.value == "AR") "الرجاء إدخال كلمة المرور" else "Please enter your password"
            return
        }

        isAuthLoading.value = true
        authError.value = ""

        viewModelScope.launch {
            val profile = repository.getUserProgressOnce(phone)
            isAuthLoading.value = false

            if (profile == null || !profile.isRegistered || profile.passwordHash != password) {
                authError.value = if (_language.value == "AR") "خطأ في رقم الهاتف أو كلمة المرور!" else "Incorrect phone number or password!"
                return@launch
            }

            prefs.edit()
                .putString("saved_user_id", phone)
                .putBoolean("is_logged_in", true)
                .apply()

            _currentUserId.value = phone
            _isLoggedIn.value = true
            clearAuthForm()
            navigateTo("home")
        }
    }

    fun logout() {
        viewModelScope.launch {
            prefs.edit()
                .remove("saved_user_id")
                .putBoolean("is_logged_in", false)
                .apply()

            _currentUserId.value = "default_user"
            _isLoggedIn.value = false
            clearAuthForm()
            navigateTo("auth")
        }
    }

    fun deleteUserAccountAndData() {
        viewModelScope.launch {
            val phone = _currentUserId.value
            if (phone.isNotEmpty() && phone != "default_user") {
                // Delete user's posted listings
                val adsToDelete = listings.value.filter { 
                    it.phone == phone || it.ownerName.trim().equals(phone.trim(), ignoreCase = true) 
                }
                adsToDelete.forEach {
                    repository.deleteListing(it)
                }

                // Delete user's active service requests
                val reqsToDelete = serviceRequests.value.filter { 
                    it.phone == phone || it.requesterName.trim().equals(phone.trim(), ignoreCase = true) 
                }
                reqsToDelete.forEach {
                    repository.deleteServiceRequest(it)
                }

                // Reset user progress (SQLite & Local Flow)
                val emptyProgress = UserProgress(
                    userId = phone,
                    username = "Deleted User",
                    phone = "",
                    location = "",
                    farmSpecialization = "",
                    farmSizeFeddans = 0,
                    accountTier = "FREE",
                    appliedJobs = "",
                    appliedEvents = ""
                )
                repository.saveUserProgress(emptyProgress)
            }

            // Accomplish logout
            logout()
        }
    }

    fun updateUserProfile(username: String, phone: String, location: String, farmSpecialization: String, farmSizeFeddans: Int) {
        viewModelScope.launch {
            val currentProg = userProgress.value
            val updated = currentProg.copy(
                username = username,
                phone = phone,
                location = location,
                farmSpecialization = farmSpecialization,
                farmSizeFeddans = farmSizeFeddans
            )
            repository.saveUserProgress(updated)
        }
    }

    fun continueAsGuest() {
        _currentUserId.value = "default_user"
        _isLoggedIn.value = false
        clearAuthForm()
        navigateTo("home")
    }

    fun selectWeatherRegion(regionId: String) {
        _selectedWeatherRegion.value = regionId
        loadWeatherForActiveRegion()
    }

    fun runIfRegisteredOrAuth(action: () -> Unit) {
        if (userProgress.value.isRegistered) {
            action()
        } else {
            val isAr = _language.value == "AR"
            _toastMessage.value = if (isAr) {
                "الرجاء تسجيل الدخول إلى التطبيق للاستفادة من خدماته"
            } else {
                "Please sign in to the app to benefit from its services"
            }
            navigateTo("auth")
        }
    }

    fun loadWeatherForActiveRegion() {
        val regionId = _selectedWeatherRegion.value
        _weatherState.value = generateSeedWeatherData(regionId)
        _aiWeatherAdvisory.value = "" // Reset AI report when region shifts
    }

    fun refreshWeatherTelemetry() {
        val current = _weatherState.value ?: return
        val tempChange = (-2..2).random()
        val humChange = (-5..5).random()
        val moistChange = (-4..4).random()
        val windChange = (-3..3).random()
        
        val updated = current.copy(
            currentTemp = (current.currentTemp + tempChange).coerceIn(25, 48),
            humidity = (current.humidity + humChange).coerceIn(10, 95),
            soilMoisture = (current.soilMoisture + moistChange).coerceIn(5, 95),
            windSpeed = (current.windSpeed + windChange).coerceIn(4, 30),
            evapotranspiration = (current.evapotranspiration + ((-5..5).random() / 10.0)).coerceIn(2.0, 11.0)
        )
        _weatherState.value = updated
        _aiWeatherAdvisory.value = "" // Recalibrate advisory
    }

    fun generateAiWeatherAdvisory() {
        val currentWeather = _weatherState.value ?: return
        _isLoadingWeatherAi.value = true
        _aiWeatherAdvisory.value = ""
        viewModelScope.launch(Dispatchers.IO) {
            val languageCode = _language.value
            val isArabic = languageCode == "AR"
            
            val systemPrompt = """
                You are a senior Sudanese Agrometeorologist and specialist at the Agricultural Research Corporation (ARC) of Sudan.
                Provide an expert daily farming weather advisory report based on the provided real-time conditions.
                Write directly, practical, in the target language (${if (isArabic) "Arabic with Sudanese terms" else "English with local agricultural terms"}).
                Address the user as a fellow farmer, keep it encouraging, and specify 3 concrete planning actions for today.
            """.trimIndent()
            
            val weatherDetailsPrompt = """
                Region: ${if (isArabic) currentWeather.nameAr else currentWeather.nameEn}
                Current Temperature: ${currentWeather.currentTemp}°C
                Relative Humidity: ${currentWeather.humidity}%
                Precipitation / Rain Chance: ${currentWeather.rainChance}%
                Wind Speed: ${currentWeather.windSpeed} km/h (${currentWeather.windDirection})
                Soil Moisture Index: ${currentWeather.soilMoisture}%
                Potential Evapotranspiration (ET): ${currentWeather.evapotranspiration} mm/day
                Current Soil & Solar Radiation: ${currentWeather.solarRadiation} W/m²
                Dominant Agricultural Crop: ${if (isArabic) currentWeather.cropTypeAr else currentWeather.cropTypeEn}
                
                Please generate a formatted agricultural meteorological report guiding irrigation schedule, sowing/spraying safety, and land preparation.
            """.trimIndent()

            val apiKey = GeminiService.getApiKey()
            val text = if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
                kotlinx.coroutines.delay(1200) // Simulated loading delay
                getStaticAdvisoryForRegion(currentWeather.regionId, isArabic)
            } else {
                try {
                    val requestBody = GeminiRequest(
                        contents = listOf(Content(parts = listOf(Part(text = weatherDetailsPrompt)))),
                        systemInstruction = Content(parts = listOf(Part(text = systemPrompt)))
                    )
                    val response = GeminiService.api.generateContent(apiKey, requestBody)
                    var responseText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                    if (responseText.isNullOrEmpty()) {
                        getStaticAdvisoryForRegion(currentWeather.regionId, isArabic)
                    } else {
                        responseText
                    }
                } catch (e: Exception) {
                    getStaticAdvisoryForRegion(currentWeather.regionId, isArabic)
                }
            }
            
            launch(Dispatchers.Main) {
                _aiWeatherAdvisory.value = text
                _isLoadingWeatherAi.value = false
            }
        }
    }

    private fun generateSeedWeatherData(regionId: String): RegionalWeather {
        return when (regionId) {
            "gezira" -> RegionalWeather(
                regionId = "gezira",
                nameAr = "ولاية الجزيرة - مشروع الجزيرة",
                nameEn = "Al Jazirah - Gezira Scheme",
                currentTemp = 38,
                humidity = 45,
                rainChance = 15,
                windSpeed = 10,
                windDirection = "NE",
                soilMoisture = 60,
                evapotranspiration = 6.2,
                solarRadiation = 780,
                cropTypeAr = "الذرة الرفيعة والقطن والقمح",
                cropTypeEn = "Sorghum, Cotton & Wheat",
                forecast3Day = listOf(
                    ForecastDay("غداً", "Tomorrow", 39, 24, 20, "غائم جزئياً", "Partly Cloudy"),
                    ForecastDay("بعد غد", "Day 2", 37, 23, 10, "مشمس صافي", "Mostly Sunny"),
                    ForecastDay("اليوم الثالث", "Day 3", 38, 25, 5, "رياح خفيفة", "Clear Skies")
                )
            )
            "qadarif" -> RegionalWeather(
                regionId = "qadarif",
                nameAr = "القضارف - حزام الزراعة المطرية",
                nameEn = "Al Qadarif - Rain-fed Belt",
                currentTemp = 35,
                humidity = 65,
                rainChance = 55,
                windSpeed = 12,
                windDirection = "SW",
                soilMoisture = 72,
                evapotranspiration = 4.8,
                solarRadiation = 620,
                cropTypeAr = "السمسم و زهرة الشمس والذرة طابت",
                cropTypeEn = "Sesame, Sunflowers & Tabat Sorghum",
                forecast3Day = listOf(
                    ForecastDay("غداً", "Tomorrow", 34, 21, 60, "زخات أمطار وتجمع بروق", "Scattered Showers"),
                    ForecastDay("بعد غد", "Day 2", 33, 20, 45, "أمطار خفيفة صباحية", "Light Morning Rain"),
                    ForecastDay("اليوم الثالث", "Day 3", 35, 22, 15, "غائم مع رطوبة عالية", "Overcast & Humid")
                )
            )
            "khartoum" -> RegionalWeather(
                regionId = "khartoum",
                nameAr = "ولاية الخرطوم - مزارع النيل والبرسيم",
                nameEn = "Khartoum - Nile Veg Schemes",
                currentTemp = 42,
                humidity = 18,
                rainChance = 0,
                windSpeed = 16,
                windDirection = "N",
                soilMoisture = 35,
                evapotranspiration = 8.5,
                solarRadiation = 890,
                cropTypeAr = "الأعلاف (البرسيم)، الخضروات والبطاطس",
                cropTypeEn = "Alfalfa Fodder, Vegetables & Potatoes",
                forecast3Day = listOf(
                    ForecastDay("غداً", "Tomorrow", 43, 27, 0, "شديد الحرارة مع رياح مثيرة للغبار", "Drying Winds & Dusty"),
                    ForecastDay("بعد غد", "Day 2", 42, 26, 0, "مشمس جاف وصافي", "Extremely Sunny & Dry"),
                    ForecastDay("اليوم الثالث", "Day 3", 41, 25, 0, "حرارة مرتفعة طوال اليوم", "Clear & Very Hot")
                )
            )
            "river_nile" -> RegionalWeather(
                regionId = "river_nile",
                nameAr = "ولاية نهر النيل - البساتين والموالح",
                nameEn = "River Nile - Orchards & Citrus",
                currentTemp = 41,
                humidity = 22,
                rainChance = 0,
                windSpeed = 14,
                windDirection = "NE",
                soilMoisture = 40,
                evapotranspiration = 8.0,
                solarRadiation = 840,
                cropTypeAr = "المانجو والموالح والبلح والقمح الشتوي",
                cropTypeEn = "Mangoes, Citrus, Dates & Winter Wheat",
                forecast3Day = listOf(
                    ForecastDay("غداً", "Tomorrow", 42, 25, 0, "مشمس وحار جداً نهاراً", "Dry & Bright Sun"),
                    ForecastDay("بعد غد", "Day 2", 41, 24, 0, "صافي ومناسب للجمع والحصاد", "Fair Harvest Conditions"),
                    ForecastDay("اليوم الثالث", "Day 3", 40, 23, 0, "مشمس هادئ الرياح", "Sunny with Calm Breeze")
                )
            )
            "sennar" -> RegionalWeather(
                regionId = "sennar",
                nameAr = "ولاية سنار - السوكي والمزارع المروية",
                nameEn = "Sennar - Irrigated Schemes",
                currentTemp = 37,
                humidity = 50,
                rainChance = 25,
                windSpeed = 9,
                windDirection = "S",
                soilMoisture = 52,
                evapotranspiration = 5.5,
                solarRadiation = 720,
                cropTypeAr = "قصب السكر، الموز والجوافة والمحاصيل الحقلية",
                cropTypeEn = "Sugarcane, Bananas, Guavas & Field Crops",
                forecast3Day = listOf(
                    ForecastDay("غداً", "Tomorrow", 38, 23, 30, "غائم مع فرصة أمطار عابرة", "Intermittent Clouds"),
                    ForecastDay("بعد غد", "Day 2", 36, 22, 10, "مشمس رطب ملائم للمحاصيل", "Humid & Pleasant"),
                    ForecastDay("اليوم الثالث", "Day 3", 37, 23, 5, "صحو مع سحب خفيفة متفرقة", "Scattered High Clouds")
                )
            )
            "kassala" -> RegionalWeather(
                regionId = "kassala",
                nameAr = "كسلا - مزارع القاش والموز",
                nameEn = "Kassala - Gash Spate Fields",
                currentTemp = 39,
                humidity = 38,
                rainChance = 15,
                windSpeed = 15,
                windDirection = "E",
                soilMoisture = 48,
                evapotranspiration = 6.9,
                solarRadiation = 770,
                cropTypeAr = "البصل والموز والذرة الرفيعة والبابايا",
                cropTypeEn = "Onions, Bananas, Sorghum & Papaya",
                forecast3Day = listOf(
                    ForecastDay("غداً", "Tomorrow", 40, 24, 10, "رياح نشطة شرقية مثيرة للأتربة", "East Dust Winds"),
                    ForecastDay("بعد غد", "Day 2", 38, 23, 20, "غائم جزئياً لطيف نهاراً", "Mild Sky Coverage"),
                    ForecastDay("اليوم الثالث", "Day 3", 39, 24, 5, "مشمس ورياح هادئة", "Sunny with Light Wind")
                )
            )
            "kordofan" -> RegionalWeather(
                regionId = "kordofan",
                nameAr = "شمال كردفان - حزام الصمغ والكداد",
                nameEn = "North Kordofan - Gum Arabic Belt",
                currentTemp = 38,
                humidity = 28,
                rainChance = 5,
                windSpeed = 18,
                windDirection = "N",
                soilMoisture = 30,
                evapotranspiration = 7.5,
                solarRadiation = 860,
                cropTypeAr = "أشجار الهشاب (الصمغ العربي) والفول السوداني والكركديه",
                cropTypeEn = "Acacia Senegal (Gum Arabic), Groundnuts & Hibiscus (Karkadeh)",
                forecast3Day = listOf(
                    ForecastDay("غداً", "Tomorrow", 39, 25, 0, "جاف وعواصف رملية خفيفة نهاراً", "Dry Trade Winds"),
                    ForecastDay("بعد غد", "Day 2", 38, 24, 10, "صافي ومناسب لحصاد الفول السوداني", "Ideal Harvest Window"),
                    ForecastDay("اليوم الثالث", "Day 3", 37, 23, 20, "غائم جزئياً مع فرصة ضئيلة للرذاذ", "Overcast Cooling")
                )
            )
            else -> generateSeedWeatherData("gezira")
        }
    }

    private fun getStaticAdvisoryForRegion(regionId: String, isArabic: Boolean): String {
        return when (regionId) {
            "gezira" -> if (isArabic) {
                "🌾 الأرصاد والإرشاد الزراعي - مشروع الجزيرة:\n\n" +
                "1. **تنظيم مناوبات الري**: رطوبة التربة ممتازة حالياً (60%). نوصي بتأخير الدورة القادمة لريات الذرة ليوم واحد لضمان تنصيف المياه واستقرار نمو الجذور دون تعفن.\n" +
                "2. **رش المبيدات والمكافحة**: سرعة الرياح مواتية جداً (10 كم/ساعة). أفضل وقت للرش الوقائي والورقي هو من الساعة 6 صباحاً حتى 9 صباحاً لتفادي رياح فترة الظهيرة.\n" +
                "3. **التسميد النيتروجيني**: قم بإضافة سماد اليوريا لسراب القطن قبل الري القادم مباشرة للمحافظة على الفائدة القصوى وعدم تبخر غاز الأمونيا بسبب الحرارة."
            } else {
                "🌾 Agro-Advisory Report - Gezira Scheme:\n\n" +
                "1. **Irrigation Control**: Current soil moisture is optimal (60%). Delay the next irrigation rota for sorghum crops by 24 hours to prevent pooling and soil logging near roots.\n" +
                "2. **Application Safety**: Wind speed is low (10 km/h NE). Condition is perfect for insecticide and foliar spraying between 6:00 AM and 9:00 AM.\n" +
                "3. **Urea Supplement**: Apply nitrogen fertilizer directly down the ridge before the scheduled flood irrigation to prevent nitrogen volatilization under high sun heat."
            }
            "qadarif" -> if (isArabic) {
                "🌾 الأرصاد والإرشاد الزراعي - القضارف:\n\n" +
                "1. **مراقبة هطول الأمطار**: رطوبة مرتفعة (65%) مع احتمال أمطار هطول (55%). يرجى تفادي ري الزراعة الإضافية والاعتماد الكلي على السماء.\n" +
                "2. **حماية المجموع الخضري للسمسم**: البكتيريا والفطريات تنشط مع الرطوبة. راقب السرايب وأجر الكشف الدوري لمرض عفن الساق المائي.\n" +
                "3. **تأجيل الرش الكيماوي**: تجنب رش أي مبيدات حشرية أو مغذيات ورقية خلال الـ 48 ساعة القادمة، فالأمطار المتوقعة ستغسل الكيماويات فوراً وهدراً للميزانية."
            } else {
                "🌾 Agro-Advisory Report - Al Qadarif Rain-fed schemes:\n\n" +
                "1. **Rainfall Optimization**: Strong probability of heavy showers (55% rain chance). Avoid manual watering, let the crop cycle leverage rain runoff.\n" +
                "2. **Damping-Off Risk**: High relative humidity (65%) elevates fungal propagation. Walk the rows of young sesame crops to verify stem integrity.\n" +
                "3. **Postpone Agrochemicals**: Do NOT spray pesticides or foliar nutrients in the upcoming 48 hours, expected precipitation will flush out all materials, risking financial loss."
            }
            "khartoum" -> if (isArabic) {
                "🌾 الأرصاد والإرشاد الزراعي - ولاية الخرطوم:\n\n" +
                "1. **مكافحة إجهاد الحرارة العالي**: الحرارة تلامس 42 درجة والنتح شديد. يجب جدولة الري ليكون ليلاً أو في الفجر الباكر لتقليل التبخر من التربة بنسبة 40%.\n" +
                "2. **مزارع البرسيم**: مناسب تماماً لإجراء عملية الحش القادمة ثم التهوية السريعة. احرص على كبس البالات قبل ارتفاع رطوبة فجر اليوم التالي.\n" +
                "3. **وقاية الخضروات والأصناف الحساسة**: استخدم شبكات التظليل الخفيفة أو القش لتغطية حواشات الطماطم والفلفل الصغيرة لمنع احتراق الأزهار وتساقط الثمار المبكر."
            } else {
                "🌾 Agro-Advisory Report - Khartoum horticulture schemes:\n\n" +
                "1. **Thermal Stress Operations**: Temperature is extreme (42°C) with significant Evapotranspiration (8.5 mm). Transition all irrigation actions to late-evening or pre-dawn slots to trim evaporation loss by 40%.\n" +
                "2. **Alfalfa Mowing**: Conditions are solid for mowing and drying alfalfa hay. Pack and bundle standard density bales prior to the dawn humidity uptake.\n" +
                "3. **Crop Shading**: Utilize shading screens or agricultural straw for nursery rows (especially delicate tomato plants) to avoid blossom dry-drop under direct high-noon UV."
            }
            "river_nile" -> if (isArabic) {
                "🌾 الأرصاد والإرشاد الزراعي - ولاية نهر النيل:\n\n" +
                "1. **وقاية بساتين المانجو والبلح**: الري المنظم ضروري للحفاظ على جودة الثمار ومنع تشقق قشرة المانجو. تجنب إعطاء ريات خفيفة في الظهر ونظم التقطير.\n" +
                "2. **تجهيز الأرض لزراعة الشتلات**: نسبة التبخر المائي عالية جداً. احفر الحفر واخلطها بالسماد البلدي المتحلل جيداً، ثم قم بري الأرض مسبقاً ثلاث مرات قبل الغرس الفعلي.\n" +
                "3. **مكافحة حشرة جندب المحاصيل**: سرعة الرياح المعتدلة (14 كم/ساعة) ملائمة لنصب مصائد الهرمونات حول أسوار البستان للحد من الغزو الطائر."
            } else {
                "🌾 Agro-Advisory Report - River Nile fruit orchards:\n\n" +
                "1. **Mango Splits Warning**: Regulated soil hydration keeps fruit skins elastic. Ensure deep, steady drip cycles instead of erratic midday splashing to protect mango value.\n" +
                "2. **Sapling Row Preparation**: Evapotranspiration is intensive (8.0 mm/day). Mix organic compost into plantation pits, pre-water the trenches three times before root placement.\n" +
                "3. **Pest Sentinel Monitoring**: Current winds (14 km/h NE) are perfect for placing pheromone traps along boundary fences to intercept high-altitude hopper swarms."
            }
            "sennar" -> if (isArabic) {
                "🌾 الأرصاد والإرشاد الزراعي - ولاية سنار:\n\n" +
                "1. **جدولة ري قصب السكر**: نسبة رطوبة التربة متوسطة (52%). قم بفتح خطوط ري متوسطة لشد القصب في مناطق نمو القمم الزراعية.\n" +
                "2. **حفر أحواض بساتين الجوافة والمانجو**: السحب المتوقعة تخفف من وهج الشمس. باشر بتقليم الفروع الجافة ورفع الأوراق الساقطة لتفادي آفات الفاكهة.\n" +
                "3. **مكافحة الحشائش العريضة**: الطقس مناسب جداً لإزالة الحشائش يدوياً وخلط السماد العضوي لتدفئة الجذور نهاراً وتحسين التهوية الطينية."
            } else {
                "🌾 Agro-Advisory Report - Sennar schemes:\n\n" +
                "1. **Sugarcane Sluicing**: Soil-water balance is steady (52%). Open the tertiary canals to support apical meristem stretch in mature sugarcane fields.\n" +
                "2. **Orchard Maintenance**: Cloud cover will reduce solar glare. Prune dead branches from guava rows, clear fallen debris to remove pest sanctuaries.\n" +
                "3. **Weed Abatement**: Perfect window to execute broadleaf weeding and soil aerations using long-handled harrows before standard afternoon cycles."
            }
            "kassala" -> if (isArabic) {
                "🌾 الأرصاد والإرشاد الزراعي - كسلا ومزارع القاش:\n\n" +
                "1. **مزارع البصل المقاومة**: احرص على عدم زيادة منسوب مياه القاش المروية كي لا تسبب تعفن اللب وتكاثر التربة الطفيلية.\n" +
                "2. **مكافحة غبار الرياح الشرقية**: الرياح الشرقية القادمة من توتيل قد تجلب أتربة خفيفة. استخدم مصدات الرياح الطبيعية لشتلات الموز الصغيرة لتقليل فقد الرطوبة الورقية.\n" +
                "3. **إضافة الأسمدة البوتاسية**: الطقس الدافئ (39 درجة) مع رياح هادئة يحفز امتصاص البوتاسيوم. قم بالرش الورقي بحذر لتعزيز حلاوة وحجم الثمار."
            } else {
                "🌾 Agro-Advisory Report - Kassala Gash basin:\n\n" +
                "1. **Onion Curing Prep**: Keep flood-spate runoffs tightly metered to avoid damp-root decay and bulb rot in rich silt fields.\n" +
                "2. **East Dust Protection**: Active easterly winds from Mount Totil might carry silt deposits. Secure windbreaks for banana nurseries to prevent leaf dehydration.\n" +
                "3. **Potassium Application**: Warm sun (39°C) supports element transport. Apply potassium foliar fertilizer during the cool evening period to maximize crop sizing."
            }
            "kordofan" -> if (isArabic) {
                "🌾 الأرصاد والإرشاد الزراعي - كردفان والهشاب:\n\n" +
                "1. **حصاد الفول السوداني**: رطوبة التربة منخفضة جداً (30%) وهي حالة جافة نموذجية ومثالية لخلع محصول الفول السوداني وتركه ليجف بالهواء دون تعفن فطر الأفلاتوكسين.\n" +
                "2. **حماية الصمغ العربي وإطالة طق الهشاب**: الرياح النشطة (18 كم/ساعة) تساعد على تجمد الصمغ وتصلبه سريعاً على الأفرع. تجنب طق الفروع الضعيفة نهاراً منعا للتشقق.\n" +
                "3. **حماية التربة من التصحر الرملي**: الرياح تسبب تعريتها؛ تجنب الحراثة العميقة في فترات الجفاف واعتمد على الحراثة الشريطية أو تغطية التربة بقش الذرة المتبقي."
            } else {
                "🌾 Agro-Advisory Report - Kordofan groundnut & Acacia belts:\n\n" +
                "1. **Groundnut Harvesting**: Low soil-moisture (30%) represents ideal conditions for uprooting kernels. Let crops cure in open air grids to prevent critical aflatoxin mold formation.\n" +
                "2. **Gum Arabic Tapping**: Northerly drying breeze (18 km/h) speeds up sap solidification on Acacia branches. Avoid major limb stress to optimize gum tears.\n" +
                "3. **Wind Erosion Alleviation**: Sandy soils are highly vulnerable to drift. Choose zero-tillage or layout residual sorghum stalks to suppress shifting sand dunes."
            }
            else -> ""
        }
    }

    fun requestAgriculturalService(
        requesterName: String,
        phone: String,
        serviceType: String,
        serviceTypeCustom: String,
        location: String,
        details: String,
        preferredDate: String,
        budget: Double
    ) {
        viewModelScope.launch {
            val req = ServiceRequest(
                requesterName = requesterName,
                phone = phone,
                serviceType = serviceType,
                serviceTypeCustom = serviceTypeCustom,
                location = location,
                details = details,
                preferredDate = preferredDate,
                budget = budget,
                status = "PENDING"
            )
            repository.insertServiceRequest(req)
        }
    }

    fun deleteServiceRequest(request: ServiceRequest) {
        viewModelScope.launch {
            repository.deleteServiceRequest(request)
        }
    }
}

data class RegionalWeather(
    val regionId: String,
    val nameAr: String,
    val nameEn: String,
    val currentTemp: Int,
    val humidity: Int,
    val rainChance: Int,
    val windSpeed: Int,
    val windDirection: String,
    val soilMoisture: Int,
    val evapotranspiration: Double,
    val solarRadiation: Int,
    val cropTypeAr: String,
    val cropTypeEn: String,
    val forecast3Day: List<ForecastDay>
)

data class ForecastDay(
    val dayOfWeekAr: String,
    val dayOfWeekEn: String,
    val tempHigh: Int,
    val tempLow: Int,
    val rainChance: Int,
    val conditionAr: String,
    val conditionEn: String
)

data class JobOpportunity(
    val id: String,
    val title: String,
    val description: String,
    val location: String, // e.g. "Gezira", "Al Qadarif", "Kassala", "Khartoum", "Kordofan"
    val phone: String = "+249 912 345 678",
    val isCustom: Boolean = false,
    val isApproved: Boolean = true
)

data class CommunityEvent(
    val id: String,
    val title: String,
    val description: String,
    val dateLocation: String,
    val type: String, // WORKSHOP, SEMINAR, AUCTION, FORUM, TRAINING
    val isCustom: Boolean = false,
    val isApproved: Boolean = true
)
