package com.example.ui

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import kotlinx.coroutines.delay
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons as MaterialIcons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import coil.compose.AsyncImage
import com.example.data.Expert
import com.example.data.Listing
import com.example.data.ServiceRequest
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import com.example.ui.theme.EarthBrown
import com.example.ui.theme.EarthLight
import com.example.ui.theme.GreenPrimary
import com.example.ui.theme.GreenSecondary
import androidx.compose.ui.res.painterResource
import com.example.R
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.platform.LocalLayoutDirection

object Icons {
    val Default = MaterialIcons.Rounded
    val Rounded = MaterialIcons.Rounded
    val AutoMirrored = AutoMirroredIcons
}

object AutoMirroredIcons {
    val Default = MaterialIcons.AutoMirrored.Rounded
    val Filled = MaterialIcons.AutoMirrored.Rounded
    val Rounded = MaterialIcons.AutoMirrored.Rounded
}

object Tr {
    fun get(key: String, lang: String): String {
        return if (lang == "AR") {
            ar[key] ?: key
        } else {
            en[key] ?: key
        }
    }

    private val ar = mapOf(
        "app_title" to "حواشة | Hawasha",
        "app_subtitle" to "ملتقى المزارعين والخبراء السودانيين",
        "home" to "الرئيسية",
        "market" to "السوق والأسعار",
        "advisory" to "الاستشارات",
        "my_ads" to "إعلاناتي",
        "account" to "حسابي",
        "search_placeholder" to "ابحث عن محاصيل، آليات، مواشي أو خبراء...",
        "featured_events" to "الفعاليات والمزادات الكبرى",
        "categories" to "الفئات",
        "buy" to "المتجر الزراعي",
        "rent" to "تأجير معدات",
        "consult" to "استشارة خبير",
        "jobs" to "فرص وظائف",
        "recent_ads" to "أحدث عروض المتجر",
        "post_title" to "إنشاء إعلان جديد",
        "post_details" to "تفاصيل الإعلان",
        "ad_title_lbl" to "عنوان الإعلان",
        "ad_title_hint" to "مثال: طن ذرة طابت درجة أولى من القضارف",
        "ad_category_lbl" to "الفئة",
        "ad_desc_lbl" to "الوصف والمواصفات",
        "ad_desc_hint" to "اكتب جودة المنتج، سنة الحصاد، تفاصيل المزارعة...",
        "ad_price_lbl" to "السعر بمئات الآلاف (ج.س)",
        "ad_phone_lbl" to "رقم هاتفك للاتصالات والدردشة",
        "ad_images" to "صور الإعلان",
        "promote_tier" to "ترويج وتثبيت الإعلان",
        "plan_free" to "الخطة الأساسية (مجاني)",
        "plan_free_desc" to "ظهور عادي في نتائج البحث لمدة ٧ أيام",
        "plan_silver" to "الباقة الفضية (مميز)",
        "plan_silver_desc" to "تمييز الإعلان بلون خاص وزيادة رؤية ٢× لصدارة البحث",
        "plan_gold" to "الباقة الذهبية (الأعلى ترويجاً)",
        "plan_gold_desc" to "تصدر دائم لنتائج البحث ووسام تاجر موثوق ذهبي لمدة ٣٠ يوماً",
        "publish_now" to "نشر الإعلان الآن",
        "currency" to "ج.س",
        "checkout_title" to "إتمام الطلب والدفع",
        "choose_payment" to "اختر طريقة الدفع الآمنة",
        "bankak" to "بنكك (بنك الخرطوم)",
        "bankak_desc" to "الدفع المباشر الفوري الأكثر أماناً في السودان",
        "fawry" to "فوري",
        "fawry_desc" to "إتمام الشحن عبر منافذ فوري المعتمدة",
        "card" to "بطاقة ائتمان مصرفية",
        "card_desc" to "فيزا أو ماستركارد مشفر وصالح محلياً",
        "pay_and_confirm" to "تأكيد والدفع الآن",
        "payment_locked" to "جميع معاملاتك مشفرة ومصادق عليها من السيرفر الزراعي",
        "success_title" to "تم الدفع وتثبيت الإعلان بنجاح!",
        "success_desc" to "تهانينا! تم تفعيل خطتك وتم تعزيز ظهور إعلانك في الصفحة الأولى.",
        "go_to_my_ads" to "اذهب إلى إعلاناتي",
        "back_to_home" to "العودة للرئيسية",
        "certified_experts" to "خبراء ومستشارون زراعيون معتمدون",
        "expert_guarantee" to "جميع المستشارين تم التحقق من شهاداتهم المهنية من نقابة المهندسين الزراعيين",
        "chat_now" to "استشارة فورية",
        "chat_loading" to "جاري استشارة الخبير وتفعيل خرائط الأرض...",
        "analytics_title" to "إحصائيات إعلاناتي والأداء",
        "total_views" to "إجمالي المشاهدات",
        "leads" to "العملاء المحتملين والردود",
        "all" to "الكل",
        "active" to "نشط",
        "inactive" to "منتهي",
        "apply" to "تقديم طلب العمل",
        "job_title" to "الوظائف والعمالة الزراعية",
        "applied" to "تم تقديم الطلب",
        "certified" to "معتمد وموثق",
        "sudan_map" to "الخرطوم، السودان",
        "call" to "أجرِ مكالمة",
        "chat_sim" to "دردشة حواشة",
        "auth_register" to "تسجيل مستخدم جديد",
        "auth_login" to "تسجيل الدخول",
        "auth_phone" to "رقم الهاتف",
        "auth_password" to "كلمة المرور / البين كود (PIN)",
        "auth_name" to "الاسم بالكامل",
        "auth_location" to "الولاية / المنطقة",
        "auth_sms_code" to "رمز التحقق (OTP)",
        "auth_verify_sms" to "التحقق وتأكيد الحساب",
        "auth_get_sms" to "إرسال رمز التفعيل",
        "auth_guest" to "الدخول كزائر",
        "auth_has_account" to "لديك حساب بالفعل؟ سجل دخولك",
        "auth_no_account" to "ليس لديك حساب؟ سجل الآن",
        "auth_username" to "اسم المزارع / المستخدم",
        "auth_welcome" to "مرحباً بك في حواشة",
        "auth_banner_desc" to "بوابتك الإلكترونية المتكاملة لخدمات الأسواق والمزارعين في السودان",
        "logout_btn" to "تسجيل الخروج",
        "upload_image" to "تحميل صورة الإعلان",
        "image_uploaded" to "تم اختيار الصورة بنجاح!"
    )

    private val en = mapOf(
        "app_title" to "Hawasha | حواشة",
        "app_subtitle" to "Sudanese Agricultural Digital Hub",
        "home" to "Home",
        "market" to "Sûq Market & Prices",
        "advisory" to "Consultations",
        "my_ads" to "My Ads",
        "account" to "My Account",
        "search_placeholder" to "Search crops, tools, cattle or advisors...",
        "featured_events" to "Farming Events & Big Auctions",
        "categories" to "Categories",
        "buy" to "Marketplace Ads",
        "rent" to "Rent Tools/Land",
        "consult" to "Consult Specialist",
        "jobs" to "Labor Careers",
        "recent_ads" to "Recent Store Listings",
        "post_title" to "Create New Ad",
        "post_details" to "Listing Details",
        "ad_title_lbl" to "Listing Title",
        "ad_title_hint" to "e.g., 50 Bags of Sorghum from Gezira field",
        "ad_category_lbl" to "Category",
        "ad_desc_lbl" to "Description & Quality",
        "ad_desc_hint" to "Describe soil health, harvesting season, water scheme...",
        "ad_price_lbl" to "Price (Sudanese Pounds - SDG)",
        "ad_phone_lbl" to "Your Phone Code for Chat/Call",
        "ad_images" to "Socks Photos",
        "promote_tier" to "Promote Listing Status",
        "plan_free" to "Basic Listing Plan (Free)",
        "plan_free_desc" to "Standard view in searches for 7 days",
        "plan_silver" to "Silver Boost Package (Premium)",
        "plan_silver_desc" to "Highlight listing block with custom color and 2x search weight",
        "plan_gold" to "Golden Elite Package (Maximum Reach)",
        "plan_gold_desc" to "Permanent top index, verified buyer badge, Dedicated Support agent 24/7 for 30 days",
        "publish_now" to "Publish Listing Now",
        "currency" to "SDG",
        "checkout_title" to "Checkout Secure Payment",
        "choose_payment" to "Choose Secure Payment Mode",
        "bankak" to "Bankak (Bank of Khartoum)",
        "bankak_desc" to "Instant dynamic payment via Sudan's #1 digital banking solution",
        "fawry" to "Fawry Cash",
        "fawry_desc" to "Fulfill payment offline at any fawry retail node",
        "card" to "Bank Credit Card Gateway",
        "card_desc" to "Visa or MasterCard encrypted sandbox local pipeline",
        "pay_and_confirm" to "Authorize and Pay Now",
        "payment_locked" to "All banking entries are securely localized and protected by Hawasha",
        "success_title" to "Payment Confirmed Successfully!",
        "success_desc" to "Congratulations! Your boost status has been fully initialized and set active.",
        "go_to_my_ads" to "View My Ads",
        "back_to_home" to "Back to Dashboard",
        "certified_experts" to "Profile Verified Agricultural Consultants",
        "expert_guarantee" to "All specialists are profile verified and licensed by Sudan's Agronomist Guild",
        "chat_now" to "Chat & Advise",
        "chat_loading" to "Consulting scientist & activating soil maps...",
        "analytics_title" to "Store Performance Metrics",
        "total_views" to "Total Item Page Views",
        "leads" to "Interested Leads & Bids",
        "all" to "All",
        "active" to "Active",
        "inactive" to "Expired",
        "apply" to "Send Proposal",
        "job_title" to "Agronomy Labors & Fields Openings",
        "applied" to "Applied Successfully",
        "certified" to "Guild Certified",
        "sudan_map" to "Khartoum, Sudan",
        "call" to "Call Owner",
        "chat_sim" to "Send Messenger",
        "auth_register" to "Register New Account",
        "auth_login" to "Sign In",
        "auth_phone" to "Phone Number",
        "auth_password" to "Password / Secret PIN",
        "auth_name" to "Full Name",
        "auth_location" to "State / Region",
        "auth_sms_code" to "SMS (OTP) Verification Code",
        "auth_verify_sms" to "Verify & Confirm Account",
        "auth_get_sms" to "Send Activation Code",
        "auth_guest" to "Continue as Guest",
        "auth_has_account" to "Already have an account? Sign In",
        "auth_no_account" to "Don't have an account? Register Now",
        "auth_username" to "Full Name / Username",
        "auth_welcome" to "Welcome to Hawasha",
        "auth_banner_desc" to "Sudan's premier digital hub for agronomy, equipment markets, and professional consultation",
        "logout_btn" to "Log Out",
        "upload_image" to "Upload Ad Image",
        "image_uploaded" to "Image Selected Successfully!"
    )
}

@Composable
fun HawashaMainLayout(viewModel: HawashaViewModel) {
    val currentRoute by viewModel.currentRoute.collectAsStateWithLifecycle()
    val language by viewModel.language.collectAsStateWithLifecycle()

    val toastMessage by viewModel.toastMessage.collectAsStateWithLifecycle()
    val mainContext = androidx.compose.ui.platform.LocalContext.current

    LaunchedEffect(toastMessage) {
        toastMessage?.let {
            Toast.makeText(mainContext, it, Toast.LENGTH_LONG).show()
            viewModel.clearToast()
        }
    }

    CompositionLocalProvider(
        LocalLayoutDirection provides (if (language == "AR") LayoutDirection.Rtl else LayoutDirection.Ltr)
    ) {
        Scaffold(
            topBar = {
                HawashaTopBar(
                    language = language,
                    onLanguageToggle = { viewModel.toggleLanguage() },
                    onNavigateHome = { viewModel.navigateTo("home") },
                    onNavigateToInbox = { viewModel.navigateTo("direct_chats") }
                )
            },
            bottomBar = {
                if (currentRoute != "auth" && currentRoute != "post_ad" && currentRoute != "checkout" && currentRoute != "billing_success" && currentRoute != "chat_expert" && currentRoute != "careers_screen") {
                    HawashaBottomNav(
                        currentRoute = currentRoute,
                        language = language,
                        onNavigate = { viewModel.navigateTo(it) }
                    )
                }
            },
            floatingActionButton = {
                if (currentRoute == "home" || currentRoute == "market" || currentRoute == "my_ads") {
                    FloatingActionButton(
                        onClick = { viewModel.navigateTo("post_ad") },
                        containerColor = GreenPrimary,
                        contentColor = Color.White,
                        modifier = Modifier.testTag("add_ad_fab")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Post New Ad"
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(MaterialTheme.colorScheme.background)
            ) {
                when (currentRoute) {
                    "auth" -> AuthScreen(viewModel, language)
                    "home" -> HomeScreen(viewModel, language)
                    "market" -> MarketScreen(viewModel, language)
                    "experts" -> ExpertsScreen(viewModel, language)
                    "my_ads" -> MyAdsScreen(viewModel, language)
                    "account" -> AccountScreen(viewModel, language)
                    "post_ad" -> PostAdScreen(viewModel, language)
                    "checkout" -> CheckoutScreen(viewModel, language)
                    "billing_success" -> BillingSuccessScreen(viewModel, language)
                    "chat_expert" -> ChatExpertScreen(viewModel, language)
                    "careers_screen" -> CareersScreen(viewModel, language)
                    "owner_admin_portal" -> OwnerAdminPortalScreen(viewModel, language)
                    "direct_chats" -> DirectChatsScreen(viewModel, language)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HawashaTopBar(language: String, onLanguageToggle: () -> Unit, onNavigateHome: () -> Unit, onNavigateToInbox: () -> Unit) {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.onSurface
        ),
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { onNavigateHome() }
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(GreenPrimary),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Agriculture,
                        contentDescription = "Logo",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = Tr.get("app_title", language),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = Tr.get("app_subtitle", language),
                        fontSize = 9.sp,
                        color = Color.Gray
                    )
                }
            }
        },
        actions = {
            IconButton(
                onClick = { onNavigateToInbox() },
                modifier = Modifier.testTag("inbox_topbar_btn")
            ) {
                Icon(
                    imageVector = Icons.Default.Forum,
                    contentDescription = "Inbox",
                    tint = GreenPrimary
                )
            }
            Spacer(modifier = Modifier.width(4.dp))
            Button(
                onClick = { onLanguageToggle() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                modifier = Modifier
                    .padding(end = 8.dp)
                    .testTag("language_toggle_btn")
            ) {
                Text(
                    text = if (language == "AR") "English" else "العربية",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    )
}

@Composable
fun HawashaBottomNav(currentRoute: String, language: String, onNavigate: (String) -> Unit) {
    NavigationBar(
        containerColor = GreenPrimary,
        tonalElevation = 8.dp
    ) {
        val navItems = listOf(
            Triple("home", Icons.Default.Home, Tr.get("home", language)),
            Triple("market", Icons.Default.Storefront, Tr.get("market", language)),
            Triple("experts", Icons.Default.Diversity3, Tr.get("advisory", language)),
            Triple("my_ads", Icons.Default.Analytics, Tr.get("my_ads", language)),
            Triple("account", Icons.Default.Person, Tr.get("account", language))
        )

        navItems.forEach { (route, icon, label) ->
            NavigationBarItem(
                selected = currentRoute == route,
                onClick = { onNavigate(route) },
                icon = { Icon(imageVector = icon, contentDescription = label) },
                label = { Text(text = label, fontSize = 10.sp, overflow = TextOverflow.Ellipsis, maxLines = 1) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White,
                    selectedTextColor = Color.White,
                    unselectedIconColor = Color.White.copy(alpha = 0.6f),
                    unselectedTextColor = Color.White.copy(alpha = 0.6f),
                    indicatorColor = Color.White.copy(alpha = 0.15f)
                ),
                modifier = Modifier.testTag("nav_item_$route")
            )
        }
    }
}

// --- SCREEN 1: HOME ---
@Composable
fun HomeScreen(viewModel: HawashaViewModel, language: String) {
    val listings by viewModel.listings.collectAsStateWithLifecycle()
    val userProgress by viewModel.userProgress.collectAsStateWithLifecycle()
    val bookings by viewModel.bookings.collectAsStateWithLifecycle()

    val customJobsList by viewModel.customJobs.collectAsStateWithLifecycle()
    val customEventsList by viewModel.customEvents.collectAsStateWithLifecycle()

    val allHomeJobs = remember(customJobsList) {
        viewModel.defaultJobs + customJobsList.filter { it.isApproved }
    }
    val allHomeEvents = remember(customEventsList) {
        viewModel.defaultEvents + customEventsList.filter { it.isApproved }
    }

    var hubTabSelected by remember { mutableStateOf(0) } // 0 = Events, 1 = Jobs
    var homeSelectedJobForDetail by remember { mutableStateOf<JobOpportunity?>(null) }
    var homeSelectedEventForDetail by remember { mutableStateOf<CommunityEvent?>(null) }
    
    // For when clicking Apply directly from home card's details popup
    var showHomeProposalDialog by remember { mutableStateOf(false) }
    var activeHomeJobForProposal by remember { mutableStateOf<JobOpportunity?>(null) }
    var homeProposalWageInput by remember { mutableStateOf("") }
    var homeProposalWageUnit by remember { mutableStateOf("month") }
    var homeProposalStartDate by remember { mutableStateOf("Immediate | فوري") }
    var homeProposalText by remember { mutableStateOf("") }
    val homeProposalSkills = listOf("Irrigation Control", "Harvesting", "Tractor Mechanics", "Soil Fertilization", "Ploughing")
    var selectedHomeProposalSkills by remember { mutableStateOf(setOf<String>()) }

    val isArabic = language == "AR"

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Sleek Dashboard Header Profile Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.08f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(BorderStroke(1.2.dp, GreenPrimary.copy(alpha = 0.15f)), RoundedCornerShape(16.dp))
                    .testTag("home_user_dashboard_card")
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_sudan_agriculture_1781847825698),
                        contentDescription = "Sudanese Agriculture and Livestock",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .matchParentSize()
                            .alpha(0.28f)
                    )

                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                    // Profile greeting row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // Initial Avatar Badge
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(CircleShape)
                                    .background(GreenPrimary),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = (userProgress.username.firstOrNull()?.toString() ?: "S").uppercase(),
                                    color = Color.White,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                            Column {
                                Text(
                                    text = if (isArabic) "مرحباً يا مزارع،" else "Welcome, Farmer,",
                                    fontSize = 10.sp,
                                    color = Color.Gray
                                )
                                Text(
                                    text = userProgress.username,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        // Premium Farmer Tag Badge
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(32.dp))
                                .background(
                                    when (userProgress.accountTier) {
                                        "GOLD" -> Color(0xFFFFD700).copy(alpha = 0.2f)
                                        "SILVER" -> Color(0xFFC0C0C0).copy(alpha = 0.2f)
                                        else -> GreenPrimary.copy(alpha = 0.15f)
                                    }
                                )
                                .border(
                                    width = 1.dp,
                                    color = when (userProgress.accountTier) {
                                        "GOLD" -> Color(0xFFFFD700)
                                        "SILVER" -> Color(0xFFC0C0C0)
                                        else -> GreenPrimary.copy(alpha = 0.4f)
                                    },
                                    shape = RoundedCornerShape(32.dp)
                                )
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = when (userProgress.accountTier) {
                                    "GOLD" -> if (isArabic) "🥇 مميز ذهبي" else "🥇 Gold Tier"
                                    "SILVER" -> if (isArabic) "🥈 مميز فضي" else "🥈 Silver Tier"
                                    else -> if (isArabic) "🌱 مزارع نشط" else "🌱 Active Farmer"
                                },
                                fontSize = 9.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = when (userProgress.accountTier) {
                                    "GOLD" -> Color(0xFFB59410)
                                    "SILVER" -> Color(0xFF7F8C8D)
                                    else -> GreenPrimary
                                }
                            )
                        }
                    }

                    // Metadata details row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Place,
                                contentDescription = "Region icon",
                                tint = GreenPrimary,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = userProgress.location,
                                fontSize = 11.sp,
                                color = Color.DarkGray
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Spa,
                                contentDescription = "Specialization icon",
                                tint = GreenPrimary,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = userProgress.farmSpecialization,
                                fontSize = 11.sp,
                                color = Color.DarkGray
                            )
                        }
                    }

                    // Hairline divider
                    Spacer(modifier = Modifier.height(1.dp).fillMaxWidth().background(Color.LightGray.copy(alpha = 0.3f)))

                    // Statistics summary grid
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val eventsCount = userProgress.appliedEvents.split(",").filter { it.isNotEmpty() }.size
                        val jobsCount = userProgress.appliedJobs.split(",").filter { it.isNotEmpty() }.size
                        val consultsCount = bookings.size

                        HeaderStatColumn(
                            title = if (isArabic) "المزادات والورش" else "Events",
                            count = "$eventsCount",
                            icon = Icons.Default.Event,
                            onClick = { viewModel.navigateTo("home") }
                        )
                        HeaderStatColumn(
                            title = if (isArabic) "فرص العمالة" else "Jobs",
                            count = "$jobsCount",
                            icon = Icons.Default.Work,
                            onClick = { viewModel.navigateTo("careers_screen") }
                        )
                        HeaderStatColumn(
                            title = if (isArabic) "المواعيد" else "Consultations",
                            count = "$consultsCount",
                            icon = Icons.Default.Forum,
                            onClick = { viewModel.navigateTo("experts") }
                        )
                    }
                }
            }
        }

    }

        // 2. Active Scheduled Consultation notification Banner (if any bookings made)
        if (bookings.isNotEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.navigateTo("experts") }
                        .border(BorderStroke(1.dp, Color(0xFF90CAF9)), RoundedCornerShape(12.dp))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF1976D2)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.NotificationsActive,
                                contentDescription = "Active Schedule",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isArabic) "جلسة استشارية قادمة مجدولة!" else "Scheduled Consultation Session!",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0D47A1)
                            )
                            val lastBooking = bookings.last()
                            Text(
                                text = if (isArabic) 
                                    "موعدك مع المستشار ${lastBooking.expertName} في ${lastBooking.date} | ${lastBooking.time}" 
                                    else "Session with ${lastBooking.expertName} on ${lastBooking.date} at ${lastBooking.time}",
                                fontSize = 10.sp,
                                color = Color(0xFF1565C0)
                            )
                        }
                        Icon(
                            imageVector = Icons.Default.Forum,
                            contentDescription = "Chat now",
                            tint = Color(0xFF1976D2),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        // 3. Search Banner Trigger
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewModel.navigateTo("market") }
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .border(1.dp, Color.LightGray.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = Color.Gray
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = Tr.get("search_placeholder", language),
                        color = Color.Gray,
                        fontSize = 13.sp
                    )
                }
            }
        }

        // 4. Live Agricultural Crop Price Index Exchange Ticker
        item {
            CropDailyTicker(language = language, onCropSelect = { cropKeyword ->
                viewModel.updateSearchQuery(cropKeyword)
                viewModel.navigateTo("market")
            })
        }

        // 5. Agricultural Weather tracking tailors for Sudanese regions
        item {
            AgroWeatherComponent(viewModel, language)
        }

        // 6. Features Tiled Categories Grid
        item {
            Column {
                Text(
                    text = Tr.get("categories", language),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CategoryItemCard(
                        title = Tr.get("buy", language),
                        desc = if (isArabic) "سوق المحاصيل" else "Sûq Trade",
                        icon = Icons.Default.ShoppingCart,
                        bgColor = Color(0xFFE8F5E9),
                        textColor = Color(0xFF2E7D32),
                        modifier = Modifier.weight(1f),
                        onClick = {
                            viewModel.updateSelectedCategory("All")
                            viewModel.navigateTo("market")
                        }
                    )
                    CategoryItemCard(
                        title = Tr.get("rent", language),
                        desc = if (isArabic) "إيجار آليات" else "Tools & Land",
                        icon = Icons.Default.PrecisionManufacturing,
                        bgColor = Color(0xFFFFF3E0),
                        textColor = Color(0xFFE65100),
                        modifier = Modifier.weight(1f),
                        onClick = {
                            viewModel.updateSelectedCategory("machinery")
                            viewModel.navigateTo("market")
                        }
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CategoryItemCard(
                        title = Tr.get("consult", language),
                        desc = if (isArabic) "استشارة فنية" else "Get Advice",
                        icon = Icons.Default.Psychology,
                        bgColor = Color(0xFFE1F5FE),
                        textColor = Color(0xFF0288D1),
                        modifier = Modifier.weight(1f),
                        onClick = { viewModel.navigateTo("experts") }
                    )
                    CategoryItemCard(
                        title = Tr.get("jobs", language),
                        desc = if (isArabic) "عمل حقول سودانية" else "Sudan Labor",
                        icon = Icons.Default.Work,
                        bgColor = Color(0xFFEFEBE9),
                        textColor = Color(0xFF5D4037),
                        modifier = Modifier.weight(1f),
                        onClick = { viewModel.navigateTo("careers_screen") }
                    )
                }
            }
        }

        // 7. Sudan Agricultural Hub (Upcoming Events & Job Listings)
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.LightGray.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
                    .border(BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.25f)), RoundedCornerShape(16.dp))
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isArabic) "ملتقى السودان الزراعي" else "Sudan Agri Hub",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary
                    )
                    
                    TextButton(
                        onClick = { viewModel.navigateTo("careers_screen") },
                        colors = ButtonDefaults.textButtonColors(contentColor = GreenPrimary),
                        modifier = Modifier.testTag("home_go_to_careers_btn")
                    ) {
                        Text(
                            text = if (isArabic) "كل الفرص ↗" else "All Posts ↗",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Sub-Tabs within Hub: Events VS Jobs
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // TAB 1: Upcoming Events
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(
                                color = if (hubTabSelected == 0) GreenPrimary else Color.Transparent,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .border(
                                width = 1.2.dp,
                                color = if (hubTabSelected == 0) GreenPrimary else Color.Gray.copy(alpha = 0.3f),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .clickable { hubTabSelected = 0 }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Event,
                                contentDescription = null,
                                tint = if (hubTabSelected == 0) Color.White else Color.Gray,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = if (isArabic) "فعاليات قادمة" else "Upcoming Events",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (hubTabSelected == 0) Color.White else Color.Gray
                            )
                        }
                    }

                    // TAB 2: Job Openings
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(
                                color = if (hubTabSelected == 1) GreenPrimary else Color.Transparent,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .border(
                                width = 1.2.dp,
                                color = if (hubTabSelected == 1) GreenPrimary else Color.Gray.copy(alpha = 0.3f),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .clickable { hubTabSelected = 1 }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Work,
                                contentDescription = null,
                                tint = if (hubTabSelected == 1) Color.White else Color.Gray,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = if (isArabic) "فرص عمل زراعية" else "Agri Jobs",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (hubTabSelected == 1) Color.White else Color.Gray
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))

                if (hubTabSelected == 0) {
                    // --- DISPLAY UPCOMING EVENTS SLIDER ---
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(allHomeEvents) { event ->
                            val hasRegistered = userProgress.appliedEvents.split(",").contains(event.id)
                            val badgeColor = when (event.type) {
                                "WORKSHOP" -> Color(0xFF2E7D32)
                                "SEMINAR" -> Color(0xFFFF9100)
                                "AUCTION" -> Color(0xFFD32F2F)
                                "FORUM" -> Color(0xFF0288D1)
                                else -> Color(0xFF7B1FA2)
                            }
                            
                            Card(
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                modifier = Modifier
                                    .width(260.dp)
                                    .clickable { homeSelectedEventForDetail = event }
                                    .border(1.dp, Color.LightGray.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
                                    .testTag("home_event_card_${event.id}")
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Badge(containerColor = badgeColor) {
                                            Text(
                                                text = event.type,
                                                color = Color.White,
                                                fontSize = 8.sp,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                            )
                                        }
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(2.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.LocationOn,
                                                contentDescription = null,
                                                tint = Color.Gray,
                                                modifier = Modifier.size(10.dp)
                                            )
                                            Text(
                                                text = event.dateLocation.split("-").last().trim().take(12),
                                                fontSize = 9.sp,
                                                color = Color.Gray
                                            )
                                        }
                                    }

                                    Text(
                                        text = event.title,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )

                                    Text(
                                        text = event.description,
                                        fontSize = 10.sp,
                                        color = Color.Gray,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                        lineHeight = 13.sp
                                    )

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = if (isArabic) "انقر للمزيد ℹ" else "Click for info ℹ",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = GreenPrimary
                                        )

                                        Box(
                                            modifier = Modifier
                                                .background(
                                                    if (hasRegistered) Color.Gray.copy(alpha = 0.1f) else GreenPrimary.copy(alpha = 0.1f),
                                                    RoundedCornerShape(6.dp)
                                                )
                                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                        ) {
                                            Text(
                                                text = if (hasRegistered) (if (isArabic) "مسجّل" else "Registered") else (if (isArabic) "سجّل حضور" else "RSVP"),
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (hasRegistered) Color.Gray else GreenPrimary
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // --- DISPLAY AGRICULTURAL JOB OPPORTUNITIES ---
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(allHomeJobs) { job ->
                            val alreadyApplied = userProgress.appliedJobs.split(",").contains(job.id)
                            Card(
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                modifier = Modifier
                                    .width(260.dp)
                                    .clickable { homeSelectedJobForDetail = job }
                                    .border(1.dp, Color.LightGray.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
                                    .testTag("home_job_card_${job.id}")
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .background(GreenPrimary.copy(alpha = 0.08f), RoundedCornerShape(6.dp))
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = if (isArabic) "🚜 عمل زراعي" else "🚜 Agri Job",
                                                fontSize = 8.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = GreenPrimary
                                            )
                                        }
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(2.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.LocationOn,
                                                contentDescription = null,
                                                tint = Color.Gray,
                                                modifier = Modifier.size(10.dp)
                                            )
                                            Text(
                                                text = job.location,
                                                fontSize = 9.sp,
                                                color = Color.Gray
                                            )
                                        }
                                    }

                                    Text(
                                        text = job.title,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )

                                    Text(
                                        text = job.description,
                                        fontSize = 10.sp,
                                        color = Color.Gray,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                        lineHeight = 13.sp
                                    )

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = if (isArabic) "اطلب تفاصيل ℹ" else "View details ℹ",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = GreenPrimary
                                        )

                                        Box(
                                            modifier = Modifier
                                                .background(
                                                    if (alreadyApplied) Color.Gray.copy(alpha = 0.1f) else GreenPrimary.copy(alpha = 0.1f),
                                                    RoundedCornerShape(6.dp)
                                                )
                                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                        ) {
                                            Text(
                                                text = if (alreadyApplied) (if (isArabic) "تم التقديم" else "Applied") else (if (isArabic) "التقديم الآن" else "Apply"),
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (alreadyApplied) Color.Gray else GreenPrimary
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // 8. Recent Market listings
        item {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = Tr.get("recent_ads", language),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    TextButton(onClick = { viewModel.navigateTo("market") }) {
                        Text(text = if (language == "AR") "عرض الكل" else "See All", color = GreenPrimary)
                    }
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    listings.filter { it.promotionalTier != "INACTIVE" && it.isApproved }.take(3).forEach { listing ->
                        listingCard(
                            listing = listing,
                            language = language,
                            onChatClick = {
                                viewModel.setActiveChat(listing.phone, listing.ownerName)
                                viewModel.navigateTo("direct_chats")
                            },
                            onClick = {
                                viewModel.updateSearchQuery(listing.title)
                                viewModel.navigateTo("market")
                            }
                        )
                    }
                }
            }
        }
    }

    // --- HOME SCREEN EVENTS & JOBS DETAIL DIALOGS ---
    val homeContext = androidx.compose.ui.platform.LocalContext.current

    if (homeSelectedJobForDetail != null) {
        val job = homeSelectedJobForDetail!!
        val alreadyApplied = userProgress.appliedJobs.split(",").contains(job.id)
        AlertDialog(
            onDismissRequest = { homeSelectedJobForDetail = null },
            title = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Work,
                        contentDescription = null,
                        tint = GreenPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = if (isArabic) "تفاصيل فرصة العمل" else "Job Opportunity Details",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = job.title,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "${job.location} | Sudan",
                            fontSize = 12.sp,
                            color = Color.Gray,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))

                    Text(
                        text = if (isArabic) "وصف الوظيفة والمميزات:" else "Job Description & Responsibilities:",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = job.description,
                        fontSize = 12.sp,
                        color = Color.DarkGray,
                        lineHeight = 17.sp
                    )

                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Phone,
                            contentDescription = null,
                            tint = GreenPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                        Column {
                            Text(
                                text = if (isArabic) "جهة الاتصال المباشر" else "Direct Contact Phone",
                                fontSize = 10.sp,
                                color = Color.Gray
                            )
                            Text(
                                text = job.phone,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    if (job.isCustom) {
                        Box(
                            modifier = Modifier
                                .background(GreenSecondary, RoundedCornerShape(8.dp))
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = if (isArabic) "مضافة بواسطة المجتمع المحلي" else "Posted by local community member",
                                fontSize = 10.sp,
                                color = GreenPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val uriHandler = androidx.compose.ui.platform.LocalUriHandler.current
                    OutlinedButton(
                        onClick = {
                            try {
                                uriHandler.openUri("tel:${job.phone}")
                            } catch (e: Exception) {
                                Toast.makeText(homeContext, "Cannot place call directly: ${job.phone}", Toast.LENGTH_SHORT).show()
                            }
                        },
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = GreenPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f).height(38.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = if (isArabic) "اتصل" else "Call", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = {
                            viewModel.applyForJob(job.id)
                            Toast.makeText(
                                homeContext,
                                if (isArabic) "تم تقديم طلب العمل بنجاح وجاري التواصل!" else "Application submitted successfully!",
                                Toast.LENGTH_SHORT
                            ).show()
                            homeSelectedJobForDetail = null
                        },
                        enabled = !alreadyApplied,
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f).height(38.dp).testTag("home_detail_apply_btn_${job.id}")
                    ) {
                        Text(
                            text = if (alreadyApplied) {
                                if (isArabic) "تم التقديم" else "Applied"
                            } else {
                                if (isArabic) "التقديم الآن" else "Apply"
                            },
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { homeSelectedJobForDetail = null }) {
                    Text(text = if (isArabic) "إغلاق" else "Close", color = Color.Gray)
                }
            },
            shape = RoundedCornerShape(16.dp),
            containerColor = MaterialTheme.colorScheme.surface
        )
    }

    if (homeSelectedEventForDetail != null) {
        val event = homeSelectedEventForDetail!!
        val hasRegistered = userProgress.appliedEvents.split(",").contains(event.id)
        val badgeColor = when (event.type) {
            "WORKSHOP" -> Color(0xFF2E7D32)
            "SEMINAR" -> Color(0xFFFF9100)
            "AUCTION" -> Color(0xFFD32F2F)
            "FORUM" -> Color(0xFF0288D1)
            else -> Color(0xFF7B1FA2)
        }
        AlertDialog(
            onDismissRequest = { homeSelectedEventForDetail = null },
            title = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Event,
                        contentDescription = null,
                        tint = GreenPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = if (isArabic) "تفاصيل الفعالية الزراعية" else "Agri Event Details",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Badge(containerColor = badgeColor) {
                        Text(
                            text = event.type,
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }

                    Text(
                        text = event.title,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CalendarToday,
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = event.dateLocation,
                            fontSize = 12.sp,
                            color = Color.Gray,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))

                    Text(
                        text = if (isArabic) "جدول وموضوع الفعالية:" else "Event Schedule & Topic:",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = event.description,
                        fontSize = 12.sp,
                        color = Color.DarkGray,
                        lineHeight = 17.sp
                    )

                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))

                    if (event.isCustom) {
                        Box(
                            modifier = Modifier
                                .background(GreenSecondary, RoundedCornerShape(8.dp))
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = if (isArabic) "تمت إضافتها بواسطة المجتمع" else "Hosted by local cooperative member",
                                fontSize = 10.sp,
                                color = GreenPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        Text(
                            text = if (isArabic) "الراعي الرسمي: وزارة الزراعة والغابات السودانية" else "Sponsor: Sudan Ministry of Agriculture & Forestry",
                            fontSize = 10.sp,
                            color = Color.Gray,
                            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.registerForEvent(event.id)
                        Toast.makeText(
                            homeContext,
                            if (isArabic) "تم تسجيل حضورك في الفعالية بنجاح!" else "Registered for community event!",
                            Toast.LENGTH_SHORT
                        ).show()
                        homeSelectedEventForDetail = null
                    },
                    enabled = !hasRegistered,
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().height(38.dp).testTag("home_detail_register_event_btn_${event.id}")
                ) {
                    Text(
                        text = if (hasRegistered) {
                            if (isArabic) "مسجل بالفعل" else "Registered"
                        } else {
                            if (isArabic) "تسجيل حضور / RSVP" else "Register / RSVP"
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { homeSelectedEventForDetail = null }) {
                    Text(text = if (isArabic) "إغلاق" else "Close", color = Color.Gray)
                }
            },
            shape = RoundedCornerShape(16.dp),
            containerColor = MaterialTheme.colorScheme.surface
        )
    }
}

data class Quadruple<A, B, C, D, E>(val first: A, val second: B, val third: C, val fourth: D, val fifth: E)

@Composable
fun HeaderStatColumn(
    title: String,
    count: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable { onClick() }
            .padding(4.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = GreenPrimary,
                modifier = Modifier.size(12.dp)
            )
            Text(
                text = count,
                fontSize = 13.sp,
                fontWeight = FontWeight.ExtraBold,
                color = GreenPrimary
            )
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = title,
            fontSize = 9.sp,
            color = Color.Gray,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun CategoryItemCard(
    title: String,
    desc: String,
    icon: ImageVector,
    bgColor: Color,
    textColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val shadowColor = textColor.copy(alpha = 0.4f)
    Box(
        modifier = modifier
            .padding(bottom = 6.dp)
            .height(112.dp)
            .clickable { onClick() }
            .testTag("category_3d_${title.lowercase()}")
    ) {
        // Shadow/Bevel Depth layer
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(104.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 3.dp, y = 3.dp)
                .background(shadowColor, RoundedCornerShape(14.dp))
        )
        
        // Foreground interactive button card
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(
                containerColor = bgColor
            ),
            border = BorderStroke(1.5.dp, textColor.copy(alpha = 0.8f)),
            modifier = Modifier
                .fillMaxWidth()
                .height(104.dp)
                .align(Alignment.TopStart)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.65f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = textColor,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = textColor,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = desc,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Medium,
                    color = textColor.copy(alpha = 0.82f),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

// --- SCREEN 2: MARKETPLACE / STORE ---
data class CropPriceTickerItem(
    val id: String,
    val nameEn: String,
    val nameAr: String,
    val priceText: String,
    val change: String,
    val isPositive: Boolean
)

@Composable
fun CropDailyTicker(language: String, onCropSelect: (String) -> Unit) {
    val cropPrices = remember {
        listOf(
            CropPriceTickerItem("Sorghum", "Feterita Sorghum", "ذرة فتريتة", "65,000 SDG", "+2.3%", true),
            CropPriceTickerItem("Gum", "Gum Arabic Habbah", "صمغ عربي هشاب", "180,000 SDG", "+1.5%", true),
            CropPriceTickerItem("Sesame", "White Sesame", "سمسم أبيض", "110,000 SDG", "-0.8%", false),
            CropPriceTickerItem("Groundnuts", "Groundnuts", "فول سوداني", "55,000 SDG", "+4.1%", true),
            CropPriceTickerItem("Wheat", "Local Wheat", "قمح محلي", "95,000 SDG", "0.0%", true)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
            .padding(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (language == "AR") "📈 مؤشر أسعار المحاصيل اليومي" else "📈 Daily Crop Prices Exchange",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = GreenPrimary
            )
            Text(
                text = if (language == "AR") "اضغط للبحث" else "Tap to Filter",
                fontSize = 9.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Medium
            )
        }
        
        Spacer(modifier = Modifier.height(6.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(cropPrices) { item ->
                val label = if (language == "AR") item.nameAr else item.nameEn
                Card(
                    shape = RoundedCornerShape(6.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(0.5.dp, Color.LightGray.copy(alpha = 0.4f)),
                    modifier = Modifier
                        .clickable { onCropSelect(if (language == "AR") item.nameAr.substring(0, minOf(3, item.nameAr.length)) else item.id) }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = label, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                            Text(text = item.priceText, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = GreenPrimary)
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(if (item.isPositive) Color(0xFFE8F5E9) else Color(0xFFFFEBEE))
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = item.change,
                                color = if (item.isPositive) Color(0xFF2E7D32) else Color(0xFFC62828),
                                fontSize = 8.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MarketScreen(viewModel: HawashaViewModel, language: String) {
    val listings by viewModel.listings.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedRegion by viewModel.selectedRegion.collectAsStateWithLifecycle()
    val selectedSort by viewModel.selectedSort.collectAsStateWithLifecycle()
    val minPrice by viewModel.minPriceFilter.collectAsStateWithLifecycle()
    val maxPrice by viewModel.maxPriceFilter.collectAsStateWithLifecycle()

    val serviceRequests by viewModel.serviceRequests.collectAsStateWithLifecycle()
    val userProgress by viewModel.userProgress.collectAsStateWithLifecycle()

    var showServiceModal by remember { mutableStateOf(false) }
    var selectedMarketSubTab by remember { mutableStateOf(0) } // 0: Available Ads, 1: Custom Service Requests

    var showFiltersPanel by remember { mutableStateOf(false) }
    var selectedListingForDetail by remember { mutableStateOf<Listing?>(null) }
    
    var minPriceInput by remember { mutableStateOf(minPrice?.toString() ?: "") }
    var maxPriceInput by remember { mutableStateOf(maxPrice?.toString() ?: "") }

    val filteredListings = listings.filter { listing ->
        listing.promotionalTier != "INACTIVE" && listing.isApproved &&
        (selectedCategory == "All" || listing.category == selectedCategory) &&
        (selectedRegion == "All" || listing.location.contains(selectedRegion, ignoreCase = true)) &&
        (searchQuery.isEmpty() || listing.title.contains(searchQuery, ignoreCase = true) || 
         listing.description.contains(searchQuery, ignoreCase = true)) &&
        (minPrice == null || listing.price >= minPrice!!) &&
        (maxPrice == null || listing.price <= maxPrice!!)
    }.sortedWith { a, b ->
        when (selectedSort) {
            "price_asc" -> a.price.compareTo(b.price)
            "price_desc" -> b.price.compareTo(a.price)
            "newest" -> b.timestamp.compareTo(a.timestamp)
            else -> { // tier_desc / default: GOLD first, then SILVER, then FREE/default
                val rankA = when (a.promotionalTier) {
                    "GOLD" -> 3
                    "SILVER" -> 2
                    "FREE" -> 1
                    else -> 0
                }
                val rankB = when (b.promotionalTier) {
                    "GOLD" -> 3
                    "SILVER" -> 2
                    "FREE" -> 1
                    else -> 0
                }
                if (rankA != rankB) rankB.compareTo(rankA)
                else b.timestamp.compareTo(a.timestamp)
            }
        }
    }

    val filteredServiceRequests = serviceRequests.filter { req ->
        (selectedRegion == "All" || req.location.contains(selectedRegion, ignoreCase = true)) &&
        (searchQuery.isEmpty() || req.details.contains(searchQuery, ignoreCase = true) || 
         req.serviceType.contains(searchQuery, ignoreCase = true) || req.serviceTypeCustom.contains(searchQuery, ignoreCase = true))
    }

    val goldListings = listings.filter { 
        it.promotionalTier == "GOLD" && it.isApproved && 
        (selectedCategory == "All" || it.category == selectedCategory) &&
        (selectedRegion == "All" || it.location.contains(selectedRegion, ignoreCase = true))
    }

    LaunchedEffect(selectedCategory) {
        if (selectedCategory != "All" && selectedCategory != "services" && selectedCategory != "machinery") {
            selectedMarketSubTab = 0
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("market_screen_lazy_column"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Daily crop pricing index ticker
        item {
            CropDailyTicker(language = language, onCropSelect = { cropKeyword ->
                viewModel.updateSearchQuery(cropKeyword)
            })
        }

        // Search Bar Input with toggle filter button
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.updateSearchQuery(it) },
                    placeholder = { Text(text = Tr.get("search_placeholder", language), fontSize = 12.sp) },
                    leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = "Search icon") },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                                Icon(imageVector = Icons.Default.Clear, contentDescription = "Clear query")
                            }
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("market_search_input"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = GreenPrimary,
                        unfocusedBorderColor = Color.LightGray
                    ),
                    singleLine = true
                )

                IconButton(
                    onClick = { showFiltersPanel = !showFiltersPanel },
                    modifier = Modifier
                        .size(48.dp)
                        .background(if (showFiltersPanel) GreenPrimary else Color.Transparent, RoundedCornerShape(12.dp))
                        .border(1.dp, if (showFiltersPanel) GreenPrimary else Color.LightGray, RoundedCornerShape(12.dp))
                ) {
                    Icon(
                        imageVector = Icons.Default.FilterList,
                        contentDescription = "Toggle Filters",
                        tint = if (showFiltersPanel) Color.White else Color.DarkGray
                    )
                }
            }
        }

        // Animated Filters and Sorting Panel
        item {
            AnimatedVisibility(
                visible = showFiltersPanel,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Card(
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, GreenPrimary.copy(alpha = 0.2f)),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Region / State Filter
                        Text(
                            text = if (language == "AR") "تصفية حسب الولاية / المنطقة" else "Filter by State / Region",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                        val regions = listOf(
                            "All" to (if (language == "AR") "كل الولايات" else "All States"),
                            "Khartoum" to (if (language == "AR") "الخرطوم" else "Khartoum"),
                            "Jazirah" to (if (language == "AR") "الجزيرة" else "Gezira"),
                            "Qadarif" to (if (language == "AR") "القضارف" else "Gadarif"),
                            "River Nile" to (if (language == "AR") "نهر النيل" else "River Nile")
                        )
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(regions) { (id, label) ->
                                FilterChip(
                                    selected = selectedRegion == id,
                                    onClick = { viewModel.updateSelectedRegion(id) },
                                    label = { Text(text = label, fontSize = 10.sp) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = GreenPrimary.copy(alpha = 0.15f),
                                        selectedLabelColor = GreenPrimary
                                    )
                                )
                            }
                        }

                        // Sorters Selection
                        Text(
                            text = if (language == "AR") "ترتيب الإعلانات" else "Sort Listings By",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                        val sortOptions = listOf(
                            "tier_desc" to (if (language == "AR") "الرائد والمميز" else "Featured First"),
                            "price_asc" to (if (language == "AR") "السعر من الأقل" else "Price: Low to High"),
                            "price_desc" to (if (language == "AR") "السعر من الأعلى" else "Price: High to Low"),
                            "newest" to (if (language == "AR") "الأحدث إعلاناً" else "Newest First")
                        )
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(sortOptions) { (id, label) ->
                                FilterChip(
                                    selected = selectedSort == id,
                                    onClick = { viewModel.updateSelectedSort(id) },
                                    label = { Text(text = label, fontSize = 10.sp) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = GreenPrimary,
                                        selectedLabelColor = Color.White
                                    )
                                )
                            }
                        }

                        // Price Range Filtering
                        Text(
                            text = if (language == "AR") "نطاق السعر" else "Price Range (SDG)",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = minPriceInput,
                                onValueChange = { minPriceInput = it; viewModel.updatePriceFilters(minPriceInput.toDoubleOrNull(), maxPriceInput.toDoubleOrNull()) },
                                placeholder = { Text(text = if (language == "AR") "الأدنى" else "Min", fontSize = 10.sp) },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true,
                                modifier = Modifier.weight(1f).height(46.dp),
                                textStyle = TextStyle(fontSize = 11.sp)
                            )
                            Text("-", color = Color.Gray)
                            OutlinedTextField(
                                value = maxPriceInput,
                                onValueChange = { maxPriceInput = it; viewModel.updatePriceFilters(minPriceInput.toDoubleOrNull(), maxPriceInput.toDoubleOrNull()) },
                                placeholder = { Text(text = if (language == "AR") "الأعلى" else "Max", fontSize = 10.sp) },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true,
                                modifier = Modifier.weight(1f).height(46.dp),
                                textStyle = TextStyle(fontSize = 11.sp)
                            )
                        }

                        // Reset Filters Button
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            TextButton(
                                onClick = {
                                    viewModel.updateSelectedRegion("All")
                                    viewModel.updateSelectedSort("tier_desc")
                                    viewModel.updateSearchQuery("")
                                    viewModel.updatePriceFilters(null, null)
                                    minPriceInput = ""
                                    maxPriceInput = ""
                                },
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = if (language == "AR") "إعادة ضبط التصفية" else "Reset Filters",
                                    fontSize = 11.sp,
                                    color = Color.Red.copy(alpha = 0.8f)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Horizontal Category Chips
        item {
            val categories = listOf(
                "All" to (if (language == "AR") "الكل" else "All"),
                "crops" to (if (language == "AR") "محاصيل" else "Crops"),
                "livestock" to (if (language == "AR") "مواشي" else "Livestock"),
                "machinery" to (if (language == "AR") "آليات" else "Machinery"),
                "seeds" to (if (language == "AR") "بذور وأسمدة" else "Seeds"),
                "services" to (if (language == "AR") "خدمات وأراضي" else "Services")
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                items(categories) { (id, label) ->
                    FilterChip(
                        selected = selectedCategory == id,
                        onClick = { viewModel.updateSelectedCategory(id) },
                        label = { Text(text = label, fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = GreenPrimary,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.testTag("category_chip_$id")
                    )
                }
            }
        }

        // Service Request CTA Card & Sub-Tabs Block
        if (selectedCategory == "All" || selectedCategory == "services" || selectedCategory == "machinery") {
            item {
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.04f)),
                    border = BorderStroke(1.dp, GreenPrimary.copy(alpha = 0.15f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(GreenPrimary.copy(alpha = 0.1f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Agriculture,
                                contentDescription = "Agriculture Machine Icon",
                                tint = GreenPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (language == "AR") "طلب خدمة زراعية مخصصة" else "Request Agricultural Service",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (language == "AR") "تحتاج لتأجير آلة، حراثة أرض أو ري مخصص؟ اضغط لاختيار الخدمة وإدراج طلبك للتواصل معك." else "Need machine rental, land preparation, or customized irrigation? Request here to match with owners.",
                                fontSize = 11.sp,
                                color = Color.Gray,
                                lineHeight = 15.sp
                            )
                        }
                        Button(
                            onClick = { showServiceModal = true },
                            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier.testTag("request_service_button")
                        ) {
                            Text(
                                text = if (language == "AR") "طلب الآن" else "Request",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(4.dp))

                // Beautiful Sub-Tabs Selector
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                        .background(Color.LightGray.copy(alpha = 0.18f), RoundedCornerShape(8.dp))
                        .padding(2.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(if (selectedMarketSubTab == 0) Color.White else Color.Transparent, RoundedCornerShape(6.dp))
                            .clickable { selectedMarketSubTab = 0 }
                            .testTag("market_subtab_available"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (language == "AR") "العروض الشائعة" else "Available Ads",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (selectedMarketSubTab == 0) GreenPrimary else Color.Gray
                        )
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(if (selectedMarketSubTab == 1) Color.White else Color.Transparent, RoundedCornerShape(6.dp))
                            .clickable { selectedMarketSubTab = 1 }
                            .testTag("market_subtab_requests"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (language == "AR") "طلبات الخدمات النشطة" else "Active Service Requests",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (selectedMarketSubTab == 1) GreenPrimary else Color.Gray
                        )
                    }
                }
            }
        }

        // Horizontal Premium GOLD listings slider
        if (goldListings.isNotEmpty() && selectedCategory == "All" && searchQuery.isEmpty() && selectedRegion == "All" && selectedMarketSubTab == 0) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = if (language == "AR") "⭐ العروض الذهبية الموصى بها" else "⭐ Featured GOLD Premier Options",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFFD4AF37)
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(goldListings) { item ->
                            Card(
                                modifier = Modifier
                                    .width(220.dp)
                                    .clickable { selectedListingForDetail = item },
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(2.dp, Color(0xFFFFD700)),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFDF5))
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Badge(containerColor = Color(0xFFFFE082)) {
                                            Text(text = "GOLD", fontSize = 8.sp, fontWeight = FontWeight.Black, color = Color.Black)
                                        }
                                        Icon(imageVector = Icons.Default.Stars, contentDescription = null, tint = Color(0xFFFFD700), modifier = Modifier.size(14.dp))
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(text = item.title, fontSize = 13.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text(text = item.description, fontSize = 11.sp, color = Color.Gray, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "${item.price.toLong()} SDG",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = GreenPrimary
                                        )
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Default.LocationOn, contentDescription = null, modifier = Modifier.size(10.dp), tint = Color.Gray)
                                            Spacer(modifier = Modifier.width(2.dp))
                                            Text(text = item.location.split(",")[0], fontSize = 9.sp, color = Color.Gray, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Dual Sub-Tab Feed Segment
        if (selectedMarketSubTab == 0) {
            // Grid / Feed of Listings
            if (filteredListings.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 48.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (language == "AR") "لم يتم العثور على إعلانات تطابق هذا التصفية." else "No listings found matching filter.",
                            fontSize = 13.sp,
                            color = Color.Gray,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                items(filteredListings) { listing ->
                    listingCard(
                        listing = listing,
                        language = language,
                        onChatClick = {
                            viewModel.setActiveChat(listing.phone, listing.ownerName)
                            viewModel.navigateTo("direct_chats")
                        },
                        onClick = {
                            selectedListingForDetail = listing
                        }
                    )
                }
            }
        } else {
            // Feed of Service Requests
            if (filteredServiceRequests.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 48.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Agriculture,
                                contentDescription = "No Service Request",
                                tint = Color.LightGray,
                                modifier = Modifier.size(48.dp)
                            )
                            Text(
                                text = if (language == "AR") "لا توجد طلبات خدمة نشطة تطابق التصفية." else "No active service requests match filter.",
                                fontSize = 13.sp,
                                color = Color.Gray,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                items(filteredServiceRequests) { req ->
                    ServiceRequestCard(
                        request = req,
                        isArabic = language == "AR",
                        canRetract = req.phone == userProgress.phone || req.requesterName == userProgress.username,
                        onDelete = {
                            viewModel.deleteServiceRequest(req)
                        },
                        onChatClick = {
                            viewModel.setActiveChat(req.phone, req.requesterName)
                            viewModel.navigateTo("direct_chats")
                        }
                    )
                }
            }
        }
    }

    if (showServiceModal) {
        var reqName by remember { mutableStateOf(userProgress.username) }
        var reqPhone by remember { mutableStateOf(userProgress.phone) }
        var reqType by remember { mutableStateOf("machinery_rental") }
        var reqTypeCustom by remember { mutableStateOf("") }
        var reqLocation by remember { mutableStateOf("Al Jazirah, Wad Madani") }
        var reqLocationCustom by remember { mutableStateOf("") }
        var reqDetails by remember { mutableStateOf("") }
        var reqDate by remember { mutableStateOf("") }
        var reqBudget by remember { mutableStateOf("") }

        var validationError by remember { mutableStateOf<String?>(null) }

        val typeOptions = listOf(
            "machinery_rental" to (if (language == "AR") "تأجير آليات ومعدات" else "Machinery Rental"),
            "land_preparation" to (if (language == "AR") "تجهيز وتحضير الأراضي" else "Land Prep"),
            "crop_harvesting" to (if (language == "AR") "حصاد محاصيل ومزروعات" else "Crop Harvesting"),
            "irrigation_setup" to (if (language == "AR") "تصميم وتركيب الري" else "Irrigation Setup"),
            "pest_control" to (if (language == "AR") "وقاية محاصيل ورش آفات" else "Pest Control"),
            "other" to (if (language == "AR") "أخرى (حدد مخصصاً)" else "Other (Custom)")
        )

        val locationOptions = listOf(
            "Khartoum" to (if (language == "AR") "الخرطوم" else "Khartoum"),
            "Al Jazirah, Wad Madani" to (if (language == "AR") "الجزيرة، مدني" else "Gezira, Wad Madani"),
            "Al Qadarif" to (if (language == "AR") "القضارف" else "Al Qadarif"),
            "River Nile, Shendi" to (if (language == "AR") "نهر النيل، شندي" else "River Nile, Shendi"),
            "other" to (if (language == "AR") "ولاية أخرى" else "Other State / Location")
        )

        AlertDialog(
            onDismissRequest = { showServiceModal = false },
            title = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Agriculture,
                        contentDescription = null,
                        tint = GreenPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = if (language == "AR") "اطلب خدمة زراعية مخصصة" else "Request Agricultural Service",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = if (language == "AR") "املأ الحقول التالية وسنقوم بنشر طلبك في السوق لإخطار مزودي الآليات والخدمات في ولايتك للتواصل معك." 
                               else "Fill out the fields below. We will publish your request to match you with machine owners and service providers in your state.",
                        fontSize = 11.sp,
                        color = Color.Gray,
                        lineHeight = 15.sp
                    )

                    // 1. Requester Name
                    OutlinedTextField(
                        value = reqName,
                        onValueChange = { reqName = it },
                        label = { Text(text = if (language == "AR") "اسم طالب الخدمة" else "Your Full Name", fontSize = 11.sp) },
                        placeholder = { Text(text = "e.g. Babiker Ahmed", fontSize = 11.sp) },
                        shape = RoundedCornerShape(8.dp),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("req_name_input"),
                        textStyle = TextStyle(fontSize = 12.sp)
                    )

                    // 2. Contact Phone
                    OutlinedTextField(
                        value = reqPhone,
                        onValueChange = { reqPhone = it },
                        label = { Text(text = if (language == "AR") "رقم هاتف للتواصل" else "Contact Phone Number", fontSize = 11.sp) },
                        placeholder = { Text(text = "e.g. +249 912 345 678", fontSize = 11.sp) },
                        shape = RoundedCornerShape(8.dp),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("req_phone_input"),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        textStyle = TextStyle(fontSize = 12.sp)
                    )

                    // 3. Service Type Choice list
                    Text(
                        text = if (language == "AR") "نوع الخدمة المطلوبة" else "Select Service Type",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )
                    
                    // Box list of options
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        typeOptions.forEach { (id, label) ->
                            val isSelected = reqType == id
                            Box(
                                modifier = Modifier
                                    .background(
                                        color = if (isSelected) GreenPrimary.copy(alpha = 0.15f) else Color.LightGray.copy(alpha = 0.15f),
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                    .border(
                                        width = 1.2.dp,
                                        color = if (isSelected) GreenPrimary else Color.Transparent,
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                    .clickable { reqType = id }
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                                    .testTag("service_type_option_$id")
                            ) {
                                Text(
                                    text = label,
                                    fontSize = 10.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) GreenPrimary else Color.DarkGray
                                )
                            }
                        }
                    }

                    if (reqType == "other") {
                        OutlinedTextField(
                            value = reqTypeCustom,
                            onValueChange = { reqTypeCustom = it },
                            label = { Text(text = if (language == "AR") "حدد الخدمة المخصصة" else "Describe Custom Service", fontSize = 11.sp) },
                            shape = RoundedCornerShape(8.dp),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("req_type_custom_input"),
                            textStyle = TextStyle(fontSize = 12.sp)
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // 4. Preferred Location
                    Text(
                        text = if (language == "AR") "الولاية / المنطقة المفضلة" else "Select Preferred Location",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        locationOptions.forEach { (id, label) ->
                            val isSelected = reqLocation == id
                            Box(
                                modifier = Modifier
                                    .background(
                                        color = if (isSelected) GreenPrimary.copy(alpha = 0.15f) else Color.LightGray.copy(alpha = 0.15f),
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                    .border(
                                        width = 1.2.dp,
                                        color = if (isSelected) GreenPrimary else Color.Transparent,
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                    .clickable { reqLocation = id }
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                                    .testTag("service_location_option_${id.split(",")[0]}")
                            ) {
                                Text(
                                    text = label,
                                    fontSize = 10.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) GreenPrimary else Color.DarkGray
                                )
                            }
                        }
                    }

                    if (reqLocation == "other") {
                        OutlinedTextField(
                            value = reqLocationCustom,
                            onValueChange = { reqLocationCustom = it },
                            label = { Text(text = if (language == "AR") "حدد الولاية أو المنطقة الأخرى" else "Type Custom Location", fontSize = 11.sp) },
                            shape = RoundedCornerShape(8.dp),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("req_location_custom_input"),
                            textStyle = TextStyle(fontSize = 12.sp)
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // 5. Target Budget (SDG) and Preferred Date in Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = reqBudget,
                            onValueChange = { reqBudget = it },
                            label = { Text(text = if (language == "AR") "الميزانية المتوقعة (SDG)" else "Target Budget (SDG)", fontSize = 11.sp) },
                            placeholder = { Text(text = "e.g. 500000", fontSize = 11.sp) },
                            shape = RoundedCornerShape(8.dp),
                            singleLine = true,
                            modifier = Modifier.weight(1f).testTag("req_budget_input"),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            textStyle = TextStyle(fontSize = 12.sp)
                        )

                        OutlinedTextField(
                            value = reqDate,
                            onValueChange = { reqDate = it },
                            label = { Text(text = if (language == "AR") "تاريخ البدء المفضل" else "Preferred Date", fontSize = 11.sp) },
                            placeholder = { Text(text = "e.g. 2026-07-01", fontSize = 11.sp) },
                            shape = RoundedCornerShape(8.dp),
                            singleLine = true,
                            modifier = Modifier.weight(1f).testTag("req_date_input"),
                            textStyle = TextStyle(fontSize = 12.sp)
                        )
                    }

                    // 6. Specific Details / Description
                    OutlinedTextField(
                        value = reqDetails,
                        onValueChange = { reqDetails = it },
                        label = { Text(text = if (language == "AR") "تفاصيل الطلب والمتطلبات المحددة" else "Detailed Requirements / Specifications", fontSize = 11.sp) },
                        placeholder = { Text(text = if (language == "AR") "يرجى ذكر مواصفات الأرض، عمق الحراثة، نوع المحصول أو الآلة المطلوبة للحصاد..." else "Include land specifications, depth of plowing, expected working days, etc.", fontSize = 11.sp) },
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().height(90.dp).testTag("req_details_input"),
                        maxLines = 4,
                        textStyle = TextStyle(fontSize = 12.sp)
                    )

                    validationError?.let { err ->
                        Text(
                            text = err,
                            color = Color.Red,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val budgetDouble = reqBudget.toDoubleOrNull()
                        if (reqName.isBlank() || reqPhone.isBlank() || reqDetails.isBlank() || budgetDouble == null) {
                            validationError = if (language == "AR") "يرجى تعبئة كافة الحقول بشكل صحيح والميزانية بأرقام فقط." else "Please fill in all details and input a valid numeric budget."
                        } else {
                            val finalType = if (reqType == "other") reqTypeCustom else reqType
                            val finalLocation = if (reqLocation == "other") reqLocationCustom else reqLocation
                            val finalDate = if (reqDate.isBlank()) "Immediate" else reqDate
                            
                            viewModel.requestAgriculturalService(
                                requesterName = reqName,
                                phone = reqPhone,
                                serviceType = reqType,
                                serviceTypeCustom = finalType,
                                location = finalLocation,
                                details = reqDetails,
                                preferredDate = finalDate,
                                budget = budgetDouble
                            )
                            showServiceModal = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.testTag("submit_service_request_button")
                ) {
                    Text(text = if (language == "AR") "إرسال الطلب المخصص" else "Submit Request", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showServiceModal = false }) {
                    Text(text = if (language == "AR") "إلغاء" else "Cancel", color = Color.Gray)
                }
            },
            shape = RoundedCornerShape(16.dp)
        )
    }

    // Interactive Detailed Ad Overlay in FULL SCREEN
    if (selectedListingForDetail != null) {
        val listing = selectedListingForDetail!!
        androidx.compose.ui.window.Dialog(
            onDismissRequest = { selectedListingForDetail = null },
            properties = androidx.compose.ui.window.DialogProperties(
                usePlatformDefaultWidth = false,
                decorFitsSystemWindows = false
            )
        ) {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    // Title Bar / AppBar with Back Button
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(GreenPrimary)
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { selectedListingForDetail = null },
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Default.ArrowBack,
                                contentDescription = "back",
                                tint = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = if (language == "AR") "تفاصيل الإعلان المميز" else "Ad Premium Details",
                            fontFamily = com.example.ui.theme.CairoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = Color.White,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    // Content Scrollable section
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Title Heading - Jumbo Size Beautiful Cairo Font
                        Text(
                            text = listing.title,
                            fontFamily = com.example.ui.theme.CairoFontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 24.sp,
                            color = MaterialTheme.colorScheme.onBackground,
                            lineHeight = 32.sp
                        )

                        // Promotion Badge and Location Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Badge(
                                    containerColor = when (listing.category) {
                                        "crops" -> Color(0xFFE8F5E9)
                                        "livestock" -> Color(0xFFFFF3E0)
                                        "machinery" -> Color(0xFFE1F5FE)
                                        else -> Color(0xFFECEFF1)
                                    }
                                ) {
                                    Text(
                                        text = listing.category.uppercase(),
                                        color = Color.DarkGray,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }

                                if (listing.promotionalTier == "GOLD") {
                                    Badge(containerColor = Color(0xFFFFD700)) {
                                        Text(
                                            text = if (language == "AR") "ذهبي مميز" else "GOLD PREMIER",
                                            color = Color.Black,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                } else if (listing.promotionalTier == "SILVER") {
                                    Badge(containerColor = Color(0xFFE0E0E0)) {
                                        Text(
                                            text = if (language == "AR") "فضي" else "SILVER PROMOTED",
                                            color = Color.DarkGray,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.LocationOn,
                                    contentDescription = "location",
                                    tint = GreenPrimary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = listing.location,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Gray
                                )
                            }
                        }

                        // Huge IMMERSIVE Image layout
                        val isCustomImage = listing.imageUrl.isNotEmpty() && (
                            listing.imageUrl.contains("/") || 
                            listing.imageUrl.contains("content://") || 
                            listing.imageUrl.contains("file://")
                        )

                        if (isCustomImage) {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(240.dp)
                                    .clip(RoundedCornerShape(16.dp)),
                                colors = CardDefaults.cardColors(containerColor = Color.LightGray.copy(alpha = 0.15f))
                            ) {
                                val fileObj = java.io.File(listing.imageUrl)
                                AsyncImage(
                                    model = if (fileObj.exists()) fileObj else listing.imageUrl,
                                    contentDescription = "Immersive Listing Image",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            }
                        } else {
                            // High beauty illustrated placeholder covering a massive area of the screen
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(
                                        when (listing.category) {
                                            "machinery" -> Color(0xFFE3F2FD)
                                            "livestock" -> Color(0xFFFFF3E0)
                                            "crops" -> Color(0xFFE8F5E9)
                                            "seeds" -> Color(0xFFF1F8E9)
                                            else -> Color(0xFFECEFF1)
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Icon(
                                        imageVector = when (listing.category) {
                                            "machinery" -> Icons.Default.PrecisionManufacturing
                                            "livestock" -> Icons.Default.Agriculture
                                            "crops" -> Icons.Default.Grass
                                            "seeds" -> Icons.Default.Spa
                                            else -> Icons.Default.Category
                                        },
                                        contentDescription = "Category symbol",
                                        tint = when (listing.category) {
                                            "machinery" -> Color(0xFF1E88E5)
                                            "livestock" -> Color(0xFFFB8C00)
                                            "crops" -> Color(0xFF43A047)
                                            "seeds" -> Color(0xFF7CB342)
                                            else -> Color(0xFF546E7A)
                                        },
                                        modifier = Modifier.size(72.dp)
                                    )
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Text(
                                        text = when (listing.imageUrl) {
                                            "tractor_john_deere" -> "Deere 5075E Tractor"
                                            "hybrid_cattle" -> "Butana Dairy Hybrid"
                                            "tabat_sorghum" -> "Sorghum Feterita Seedlings"
                                            else -> listing.category.uppercase()
                                        },
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color.DarkGray
                                    )
                                }
                            }
                        }

                        // Main Price Callout Group
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.08f)),
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, GreenPrimary.copy(alpha = 0.2f))
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = if (language == "AR") "القيمة الإجمالية المطلوبة" else "Required Total Value",
                                    fontSize = 12.sp,
                                    color = Color.Gray,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = "${listing.price.toLong()} SDG",
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Black,
                                    color = GreenPrimary,
                                    fontFamily = com.example.ui.theme.CairoFontFamily
                                )
                            }
                        }

                        // Seller and Listing Age details
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AccountCircle,
                                        contentDescription = "Seller icon",
                                        tint = GreenPrimary,
                                        modifier = Modifier.size(36.dp)
                                    )
                                    Column {
                                        Text(text = if (language == "AR") "المعلن والمالك" else "Advertiser & Owner", fontSize = 10.sp, color = Color.Gray)
                                        Text(text = listing.ownerName, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Text(text = if (language == "AR") "تاريخ النشر" else "Published Date", fontSize = 10.sp, color = Color.Gray)
                                    Text(text = "Just Now", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                                }
                            }
                        }

                        // Detailed Specifications
                        Column(
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (language == "AR") "وصف وتفاصيل السلعة الزراعية" else "Agricultural Goods Description & Specs",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = listing.description,
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f),
                                lineHeight = 22.sp
                            )
                        }

                        // Secure Trading Guidelines Card (Outstanding Sudanese Context!)
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            border = BorderStroke(1.dp, Color(0xFFFFB300)),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFDE7)),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Shield, contentDescription = null, tint = Color(0xFFFFA000), modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (language == "AR") "إرشادات الأمان الرسمية لمجتمع حواشة" else "Official Hawasha Safety Recommendations",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFB77F00)
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = if (language == "AR") {
                                        "• ننصح دائما بمعاينة المحاصيل والآليات الزراعية ميدانياً قبل إتمام معاملات الدفع المالي.\n" +
                                        "• التداول باللقاء المباشر في الساحات العامة أو داخل الأسواق المتخصصة في الولاية يضمن سلامة المعاملة."
                                    } else {
                                        "• Always inspect crops, seeds, and machinery physically in the field before making any financial transactions.\n" +
                                        "• Transacting face-to-face inside official regional agricultural marketplaces ensures full security and confidence."
                                    },
                                    fontSize = 11.sp,
                                    color = Color.DarkGray,
                                    lineHeight = 16.sp
                                )
                            }
                        }
                    }

                    // Direct Action Buttons Fixed at the Bottom
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surface)
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        val context = LocalContext.current
                        Button(
                            onClick = {
                                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${listing.phone}"))
                                try { context.startActivity(intent) } catch(e: Exception) {}
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Call, contentDescription = null, modifier = Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onPrimaryContainer)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(if (language == "AR") "اتصال مباشر" else "Call Directly", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                        }

                        Button(
                            onClick = {
                                selectedListingForDetail = null
                                viewModel.setActiveChat(listing.phone, listing.ownerName)
                                viewModel.navigateTo("direct_chats")
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("in_app_chat_listing_btn"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Forum, contentDescription = null, modifier = Modifier.size(18.dp), tint = Color.White)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(if (language == "AR") "الدردشة بحواشة" else "In-App Chat", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun listingCard(listing: Listing, language: String, onChatClick: () -> Unit = {}, onClick: () -> Unit = {}) {
    val context = LocalContext.current
    val isGold = listing.promotionalTier == "GOLD"
    val isSilver = listing.promotionalTier == "SILVER"

    val borderStroke = if (isGold) {
        BorderStroke(2.dp, Color(0xFFFFD700))
    } else if (isSilver) {
        BorderStroke(1.dp, Color(0xFFC0C0C0))
    } else {
        BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.3f))
    }

    val cardColor = if (isGold) {
        Color(0xFFFFFDF2)
    } else if (isSilver) {
        Color(0xFFF7F7F7)
    } else {
        MaterialTheme.colorScheme.surface
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        border = borderStroke,
        colors = CardDefaults.cardColors(containerColor = cardColor),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("listing_card_${listing.id}")
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Category Tag details
                Badge(
                    containerColor = when (listing.category) {
                        "crops" -> Color(0xFFE8F5E9)
                        "livestock" -> Color(0xFFFFF3E0)
                        "machinery" -> Color(0xFFE1F5FE)
                        else -> Color(0xFFECEFF1)
                    },
                    modifier = Modifier.padding(bottom = 6.dp)
                ) {
                    Text(
                        text = listing.category.uppercase(),
                        color = Color.DarkGray,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }

                // Promote Status Pill
                if (isGold) {
                    Badge(containerColor = Color(0xFFFFD700)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Stars,
                                contentDescription = "Gold status",
                                tint = Color.Black,
                                modifier = Modifier.size(10.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = if (language == "AR") "مميز ذهبي" else "GOLD PREMIER",
                                color = Color.Black,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                } else if (isSilver) {
                    Badge(containerColor = Color(0xFFE0E0E0)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Verified,
                                contentDescription = "Silver status",
                                tint = Color.DarkGray,
                                modifier = Modifier.size(10.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = if (language == "AR") "فضـي مميز" else "SILVER PROMOTED",
                                color = Color.DarkGray,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // ADVERTISEMENT IMAGE PRESENTATION CARD
            val isCustomImage = listing.imageUrl.isNotEmpty() && (
                listing.imageUrl.contains("/") || 
                listing.imageUrl.contains("content://") || 
                listing.imageUrl.contains("file://")
            )
            
            if (isCustomImage) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp)
                        .clip(RoundedCornerShape(10.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color.LightGray.copy(alpha = 0.15f))
                ) {
                    val fileObj = java.io.File(listing.imageUrl)
                    AsyncImage(
                        model = if (fileObj.exists()) fileObj else listing.imageUrl,
                        contentDescription = "Listing Image",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            when (listing.category) {
                                "machinery" -> Color(0xFFE3F2FD)
                                "livestock" -> Color(0xFFFFF3E0)
                                "crops" -> Color(0xFFE8F5E9)
                                "seeds" -> Color(0xFFF1F8E9)
                                else -> Color(0xFFECEFF1)
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = when (listing.category) {
                                "machinery" -> Icons.Default.PrecisionManufacturing
                                "livestock" -> Icons.Default.Agriculture
                                "crops" -> Icons.Default.Grass
                                "seeds" -> Icons.Default.Spa
                                else -> Icons.Default.Category
                            },
                            contentDescription = "Category symbol",
                            tint = when (listing.category) {
                                "machinery" -> Color(0xFF1E88E5)
                                "livestock" -> Color(0xFFFB8C00)
                                "crops" -> Color(0xFF43A047)
                                "seeds" -> Color(0xFF7CB342)
                                else -> Color(0xFF546E7A)
                            },
                            modifier = Modifier.size(30.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = when (listing.imageUrl) {
                                "tractor_john_deere" -> "Deere 5075E Tractor"
                                "hybrid_cattle" -> "Butana Dairy Hybrid"
                                "tabat_sorghum" -> "Sorghum Feterita Seedlings"
                                else -> listing.category.uppercase()
                            },
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.DarkGray
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            Text(
                text = listing.title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = listing.description,
                fontSize = 12.sp,
                color = Color.Gray,
                modifier = Modifier.padding(vertical = 4.dp),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Divider(modifier = Modifier.padding(vertical = 6.dp), color = Color.LightGray.copy(alpha = 0.3f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Price text
                Column {
                    Text(
                        text = if (language == "AR") "إجمالي القيمة" else "Total Price",
                        fontSize = 9.sp,
                        color = Color.Gray
                    )
                    Text(
                        text = "${listing.price.toLong()} ${Tr.get("currency", language)}",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp,
                        color = GreenPrimary
                    )
                }

                // Location Details
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "location",
                        tint = Color.Gray,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = listing.location,
                        fontSize = 11.sp,
                        color = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Action CTAs (Call / Chat)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${listing.phone}"))
                        try {
                            context.startActivity(dialIntent)
                        } catch (e: Exception) {
                            Toast.makeText(context, "Phone dialer simulation: ${listing.phone}", Toast.LENGTH_LONG).show()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Call, contentDescription = "call", modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = Tr.get("call", language), fontSize = 11.sp)
                    }
                }

                OutlinedButton(
                    onClick = {
                        onChatClick()
                    },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = GreenPrimary),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, GreenPrimary),
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Forum, contentDescription = "Messenger", modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = Tr.get("chat_sim", language), fontSize = 11.sp)
                    }
                }
            }
        }
    }
}

// --- SCREEN 3: ADVISORY & EXPERTS ---
@Composable
fun ExpertsScreen(viewModel: HawashaViewModel, language: String) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val experts by viewModel.experts.collectAsStateWithLifecycle()
    val bookings by viewModel.bookings.collectAsStateWithLifecycle()

    var searchQueryLocal by remember { mutableStateOf("") }
    var selectedSpecialty by remember { mutableStateOf("All") }
    var selectedLocationFilter by remember { mutableStateOf("All") }
    var showOnlyVerified by remember { mutableStateOf(false) }
    var filterTopRated by remember { mutableStateOf(false) }

    var expertToProfile by remember { mutableStateOf<Expert?>(null) }
    var showProfileDialog by remember { mutableStateOf(false) }
    var showBookingDialog by remember { mutableStateOf(false) }

    var bookingDate by remember { mutableStateOf("") }
    var bookingTime by remember { mutableStateOf("") }
    var bookingNote by remember { mutableStateOf("") }

    // Consultant Application Form State
    var showApplyDialog by remember { mutableStateOf(false) }
    var applyNameEn by remember { mutableStateOf("") }
    var applyNameAr by remember { mutableStateOf("") }
    var applySpecEn by remember { mutableStateOf("") }
    var applySpecAr by remember { mutableStateOf("") }
    var applyLocationEn by remember { mutableStateOf("Khartoum") }
    var applyLocationAr by remember { mutableStateOf("الخرطوم") }
    var applyExperience by remember { mutableStateOf("5") }
    var applyBioEn by remember { mutableStateOf("") }
    var applyBioAr by remember { mutableStateOf("") }
    var applyAvatar by remember { mutableStateOf("dr_ahmed") }

    val filteredExperts = remember(experts, searchQueryLocal, selectedSpecialty, selectedLocationFilter, showOnlyVerified, filterTopRated) {
        experts.filter { exp ->
            val matchesSearch = if (searchQueryLocal.trim().isEmpty()) true else {
                exp.nameEn.contains(searchQueryLocal, ignoreCase = true) ||
                exp.nameAr.contains(searchQueryLocal, ignoreCase = true) ||
                exp.specialtyEn.contains(searchQueryLocal, ignoreCase = true) ||
                exp.specialtyAr.contains(searchQueryLocal, ignoreCase = true) ||
                exp.bioEn.contains(searchQueryLocal, ignoreCase = true) ||
                exp.bioAr.contains(searchQueryLocal, ignoreCase = true)
            }
            val matchesSpecialty = if (selectedSpecialty == "All") true else {
                when (selectedSpecialty) {
                    "Veterinary" -> exp.specialtyEn.contains("Vet", ignoreCase = true) || exp.specialtyAr.contains("بيطر", ignoreCase = true)
                    "Crop Protection" -> exp.specialtyEn.contains("Crop", ignoreCase = true) || exp.specialtyAr.contains("وقاي", ignoreCase = true)
                    "Irrigation" -> exp.specialtyEn.contains("Irrig", ignoreCase = true) || exp.specialtyAr.contains("ري", ignoreCase = true)
                    else -> true
                }
            }
            val matchesLoc = if (selectedLocationFilter == "All") true else {
                exp.locationEn.contains(selectedLocationFilter, ignoreCase = true) || exp.locationAr.contains(selectedLocationFilter, ignoreCase = true)
            }
            val matchesVerified = if (showOnlyVerified) exp.isVerified else true
            val matchesTopRated = if (filterTopRated) exp.rating >= 4.5 else true

            exp.isApproved && matchesSearch && matchesSpecialty && matchesLoc && matchesVerified && matchesTopRated
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Certification shield text header
        item {
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.08f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, GreenPrimary.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(GreenPrimary)
                    ) {
                        Icon(
                            imageVector = Icons.Default.VerifiedUser,
                            contentDescription = "Shield Verified",
                            tint = Color.White,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = Tr.get("certified_experts", language),
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = GreenPrimary
                        )
                        Text(
                            text = Tr.get("expert_guarantee", language),
                            fontSize = 10.sp,
                            color = Color.DarkGray
                        )
                    }
                }
            }
        }

        // Join as Consultant Banner/Button
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(GreenSecondary.copy(alpha = 0.15f))
                    .border(1.dp, GreenSecondary.copy(alpha = 0.3f), RoundedCornerShape(10.dp))
                    .clickable { viewModel.runIfRegisteredOrAuth { showApplyDialog = true } }
                    .padding(12.dp)
                    .testTag("apply_consultant_banner"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(
                        imageVector = Icons.Default.Groups,
                        contentDescription = "Join as Advisor",
                        tint = GreenPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = if (language == "AR") "انضم كخبير مستشار بمجتمعنا" else "Become an Advisory Expert",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Text(
                            text = if (language == "AR") "قدّم طلبك الآن وسيقوم مالك التطبيق بمراجعته واعتماده فوراً." else "Submit your credentials for direct review & verification by the owner.",
                            fontSize = 10.sp,
                            color = Color.Gray
                        )
                    }
                }
                Text(
                    text = if (language == "AR") "تقديم الطلب ←" else "Apply ←",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = GreenPrimary
                )
            }
        }

        // Booked Sessions Scroll panel
        if (bookings.isNotEmpty()) {
            item {
                Column {
                    Text(
                        text = if (language == "AR") "📅 جلساتك الاستشارية المحجوزة" else "📅 Your Booked Sessions",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        bookings.forEach { booking ->
                            Card(
                                shape = RoundedCornerShape(10.dp),
                                colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.05f)),
                                modifier = Modifier
                                    .width(220.dp)
                                    .border(1.dp, GreenPrimary.copy(alpha = 0.15f), RoundedCornerShape(10.dp))
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = booking.expertName,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp
                                        )
                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(4.dp))
                                                .background(GreenPrimary)
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = if (language == "AR") "مؤكد" else "Confirmed",
                                                fontSize = 8.sp,
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "📅 ${booking.date} • 🕒 ${booking.time}",
                                        fontSize = 9.sp,
                                        color = Color.DarkGray
                                    )
                                    if (booking.note.isNotEmpty()) {
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = "📝 " + booking.note,
                                            fontSize = 9.sp,
                                            color = Color.Gray,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Search text field
        item {
            OutlinedTextField(
                value = searchQueryLocal,
                onValueChange = { searchQueryLocal = it },
                placeholder = { Text(text = if (language == "AR") "ابحث عن خبير بالاسم، السيرة أو التخصص..." else "Search expert name, bio, specialty...", fontSize = 12.sp) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.Gray, modifier = Modifier.size(16.dp)) },
                trailingIcon = if (searchQueryLocal.isNotEmpty()) {
                    {
                        IconButton(onClick = { searchQueryLocal = "" }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear", tint = Color.Gray, modifier = Modifier.size(16.dp))
                        }
                    }
                } else null,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("expert_search_input"),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GreenPrimary,
                    unfocusedBorderColor = Color.LightGray.copy(alpha = 0.6f)
                )
            )
        }

        // ADVANCED DIRECTORY FILTER FILTERS BAR
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Verified switch custom chip
                FilterChip(
                    selected = showOnlyVerified,
                    onClick = { showOnlyVerified = !showOnlyVerified },
                    label = {
                        Text(
                            text = if (language == "AR") "✓ الموثقين فقط" else "🗲 Verified Only",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = "Verified Status",
                            modifier = Modifier.size(14.dp)
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = GreenPrimary.copy(alpha = 0.15f),
                        selectedLabelColor = GreenPrimary,
                        selectedLeadingIconColor = GreenPrimary
                    ),
                    shape = RoundedCornerShape(8.dp)
                )

                // Top Rated custom chip
                FilterChip(
                    selected = filterTopRated,
                    onClick = { filterTopRated = !filterTopRated },
                    label = {
                        Text(
                            text = if (language == "AR") "★ الأعلى تقييماً (4.5+)" else "★ High Rated (4.5+)",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Star Rating",
                            modifier = Modifier.size(14.dp)
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = GreenPrimary.copy(alpha = 0.15f),
                        selectedLabelColor = GreenPrimary,
                        selectedLeadingIconColor = GreenPrimary
                    ),
                    shape = RoundedCornerShape(8.dp)
                )
            }
        }

        // Specialty filter chips
        item {
            Column {
                Text(
                    text = if (language == "AR") "التخصص الاستشاري" else "Expert Specialty",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val specialties = listOf("All", "Veterinary", "Crop Protection", "Irrigation")
                    specialties.forEach { spec ->
                        val label = when (spec) {
                            "All" -> if (language == "AR") "الكل" else "All"
                            "Veterinary" -> if (language == "AR") "بيطري 🐑" else "Veterinary 🐑"
                            "Crop Protection" -> if (language == "AR") "وقاية محاصيل 🌾" else "Crop Protection 🌾"
                            "Irrigation" -> if (language == "AR") "ري ومياه 💧" else "Irrigation 💧"
                            else -> spec
                        }
                        val isSelected = selectedSpecialty == spec
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) GreenPrimary else Color.LightGray.copy(alpha = 0.15f))
                                .border(1.dp, if (isSelected) GreenPrimary else Color.Transparent, RoundedCornerShape(8.dp))
                                .clickable { selectedSpecialty = spec }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = label,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isSelected) Color.White else Color.DarkGray
                            )
                        }
                    }
                }
            }
        }

        // Location filter chips
        item {
            Column {
                Text(
                    text = if (language == "AR") "الموقع أو الولاية" else "Location State",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val locations = listOf("All", "Khartoum", "Al Jazirah", "Ad Damer")
                    locations.forEach { loc ->
                        val label = when (loc) {
                            "All" -> if (language == "AR") "الكل" else "All"
                            "Khartoum" -> if (language == "AR") "الخرطوم 🏙️" else "Khartoum 🏙️"
                            "Al Jazirah" -> if (language == "AR") "الجزيرة 🚜" else "Al Jazirah 🚜"
                            "Ad Damer" -> if (language == "AR") "الدامر 🌴" else "Ad Damer 🌴"
                            else -> loc
                        }
                        val isSelected = selectedLocationFilter == loc
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) GreenPrimary else Color.LightGray.copy(alpha = 0.15f))
                                .border(1.dp, if (isSelected) GreenPrimary else Color.Transparent, RoundedCornerShape(8.dp))
                                .clickable { selectedLocationFilter = loc }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = label,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isSelected) Color.White else Color.DarkGray
                            )
                        }
                    }
                }
            }
        }

        if (filteredExperts.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 40.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (language == "AR") "لم يتم العثور على خبراء يطابقون خيارات البحث." else "No consultants match your search filters.",
                        fontSize = 12.sp,
                        color = Color.Gray,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            items(filteredExperts) { expert ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            expertToProfile = expert
                            showProfileDialog = true
                        }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Row(modifier = Modifier.weight(1f)) {
                                // Simulated Avatar
                                Box(
                                    modifier = Modifier
                                        .size(54.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(GreenSecondary.copy(alpha = 0.5f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = "Expert Profile Picture",
                                        tint = GreenPrimary,
                                        modifier = Modifier.size(32.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = if (language == "AR") expert.nameAr else expert.nameEn,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 15.sp,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        if (expert.isVerified) {
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Icon(
                                                imageVector = Icons.Default.Verified,
                                                contentDescription = "Verified Expert Badge",
                                                tint = GreenPrimary,
                                                modifier = Modifier.size(16.dp)
                                             )
                                         }
                                     }
                                     Text(
                                         text = if (language == "AR") expert.specialtyAr else expert.specialtyEn,
                                         fontSize = 12.sp,
                                         color = GreenPrimary,
                                         fontWeight = FontWeight.SemiBold
                                     )

                                     Spacer(modifier = Modifier.height(4.dp))

                                     Row(verticalAlignment = Alignment.CenterVertically) {
                                         Icon(
                                             imageVector = Icons.Default.LocationOn,
                                             contentDescription = "loc",
                                             tint = Color.Gray,
                                             modifier = Modifier.size(12.dp)
                                         )
                                         Spacer(modifier = Modifier.width(4.dp))
                                         Text(
                                             text = if (language == "AR") expert.locationAr else expert.locationEn,
                                             fontSize = 10.sp,
                                             color = Color.Gray
                                         )
                                         Spacer(modifier = Modifier.width(10.dp))
                                         Text(
                                             text = "• ${expert.experienceYears} " + (if (language == "AR") "سنة خبرة" else "years exp"),
                                             fontSize = 10.sp,
                                             color = Color.Gray
                                         )
                                     }
                                 }
                             }

                             // Rating Star
                             Row(
                                 verticalAlignment = Alignment.CenterVertically,
                                 modifier = Modifier
                                     .clip(RoundedCornerShape(6.dp))
                                     .background(Color(0xFFFFFDE7))
                                     .padding(horizontal = 6.dp, vertical = 2.dp)
                             ) {
                                 Icon(
                                     imageVector = Icons.Default.Star,
                                     contentDescription = "Rating",
                                     tint = Color(0xFFFFB300),
                                     modifier = Modifier.size(10.dp)
                                 )
                                 Spacer(modifier = Modifier.width(3.dp))
                                 Text(
                                     text = expert.rating.toString(),
                                     fontSize = 10.sp,
                                     fontWeight = FontWeight.Bold,
                                     color = Color.Black
                                 )
                             }
                         }

                         Spacer(modifier = Modifier.height(10.dp))

                         Text(
                             text = if (language == "AR") expert.bioAr else expert.bioEn,
                             fontSize = 11.sp,
                             color = Color.Gray,
                             maxLines = 2,
                             overflow = TextOverflow.Ellipsis
                         )

                         Spacer(modifier = Modifier.height(12.dp))

                         Row(
                             modifier = Modifier.fillMaxWidth(),
                             horizontalArrangement = Arrangement.spacedBy(8.dp)
                         ) {
                             OutlinedButton(
                                 onClick = {
                                     expertToProfile = expert
                                     showProfileDialog = true
                                 },
                                 border = BorderStroke(1.dp, GreenPrimary),
                                 shape = RoundedCornerShape(10.dp),
                                 colors = ButtonDefaults.outlinedButtonColors(contentColor = GreenPrimary),
                                 modifier = Modifier
                                     .weight(1f)
                                     .height(38.dp)
                             ) {
                                 Text(text = if (language == "AR") "الملف والتقييمات" else "Profile & Reviews", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                             }

                             Button(
                                 onClick = { viewModel.startConsultation(expert) },
                                 shape = RoundedCornerShape(10.dp),
                                 colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                 modifier = Modifier
                                     .weight(1.2f)
                                     .height(38.dp)
                                     .testTag("chat_expert_${expert.id}")
                             ) {
                                 Row(verticalAlignment = Alignment.CenterVertically) {
                                     Icon(
                                         imageVector = Icons.Default.Forum,
                                         contentDescription = "Consultation chat",
                                         modifier = Modifier.size(12.dp)
                                     )
                                     Spacer(modifier = Modifier.width(4.dp))
                                     Text(text = Tr.get("chat_now", language), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                 }
                             }
                         }
                     }
                 }
             }
         }
    }

    // LISTENING TO DETAILED PROFILE DIALOG
    if (showProfileDialog && expertToProfile != null) {
        val exp = expertToProfile!!
        val progress by viewModel.userProgress.collectAsStateWithLifecycle()
        val allReviews by viewModel.expertReviews.collectAsStateWithLifecycle()
        val expReviews = remember(allReviews, exp.id) {
            allReviews.filter { it.expertId == exp.id }
        }

        var reviewFarmerName by remember(progress.username) { mutableStateOf(progress.username) }
        var reviewRatingState by remember { mutableStateOf(5) }
        var reviewCommentState by remember { mutableStateOf("") }

        val credentials = when(exp.id) {
            1 -> if (language == "AR") "بكالوريوس طب بيطري - جامعة الخرطوم (خبرة بالأوبئة)" else "BSc & MVSc in Animal Pathology - U of Khartoum"
            2 -> if (language == "AR") "دكتوراه وقاية النباتات - هيئة البحوث الزراعية بودمدني" else "Ph.D. in Crop Protection - Agricultural Research Corp"
            3 -> if (language == "AR") "ماجستير هندسة الري - جامعة السودان للعلوم والتكنولوجيا" else "MSc in Hydraulic Engineering - Sudan University of Science"
            else -> if (language == "AR") "أخصائي معتمد وموثق في الهيئة القومية" else "Certified Academic Practitioner"
        }

        val availability = if (language == "AR") "متاح: السبت - الخميس من 9 ص حتى 5 م" else "Available: Sat-Thu 9 AM - 5 PM"

        AlertDialog(
            onDismissRequest = { showProfileDialog = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Verified, contentDescription = "Verified Seal", tint = GreenPrimary, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (language == "AR") "الملف المهني للمستشار" else "Advisor Credentials",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = if (language == "AR") exp.nameAr else exp.nameEn,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = GreenPrimary
                    )
                    Text(
                        text = if (language == "AR") exp.specialtyAr else exp.specialtyEn,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp,
                        color = Color.DarkGray
                    )

                    Divider(color = Color.LightGray.copy(alpha = 0.5f))

                    Text(
                        text = if (language == "AR") "🎓 المؤهلات الأكاديمية:" else "🎓 Academic Degree:",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = Color.DarkGray
                    )
                    Text(
                        text = credentials,
                        fontSize = 10.sp,
                        color = Color.Gray
                    )

                    Text(
                        text = if (language == "AR") "⏰ التوفر والعمل الميداني:" else "⏰ Field Availability:",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = Color.DarkGray
                    )
                    Text(
                        text = availability,
                        fontSize = 10.sp,
                        color = Color.Gray
                    )

                    Text(
                        text = if (language == "AR") "💵 رسوم الجلسة:" else "💵 Service Fee:",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = Color.DarkGray
                    )
                    Text(
                        text = if (language == "AR") "مكفول ومجاني بالكامل (برعاية بنك السودان الزراعي)" else "FREE (Sponsored by Agricultural Bank of Sudan)",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = GreenPrimary
                    )

                    Text(
                        text = if (language == "AR") "📄 السيرة الذاتية الكاملة:" else "📄 Full Biography:",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = Color.DarkGray
                    )
                    Text(
                        text = if (language == "AR") exp.bioAr else exp.bioEn,
                        fontSize = 10.sp,
                        color = Color.Gray
                    )

                    Divider(color = Color.LightGray.copy(alpha = 0.5f))

                    Text(
                        text = if (language == "AR") "⭐ مراجعات المزارعين بالسودان:" else "⭐ Farmer Testimonials:",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = Color.DarkGray
                    )

                    expReviews.forEach { rv ->
                        Card(
                            shape = RoundedCornerShape(8.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.LightGray.copy(alpha = 0.1f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(text = rv.farmerName, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                                    Row {
                                        repeat(5) { starIndex ->
                                            Icon(
                                                imageVector = if (starIndex < rv.rating) Icons.Default.Star else Icons.Default.StarBorder,
                                                contentDescription = "*",
                                                tint = if (starIndex < rv.rating) Color(0xFFFFB300) else Color.LightGray,
                                                modifier = Modifier.size(10.dp)
                                            )
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(text = rv.comment, fontSize = 9.sp, color = Color.Gray)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Divider(color = Color.LightGray.copy(alpha = 0.5f))

                    Text(
                        text = if (language == "AR") "✍️ تقديم تقييم وملاحظة للمستشار:" else "✍️ Rate & Review this Expert:",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = Color.DarkGray
                    )

                    OutlinedTextField(
                        value = reviewFarmerName,
                        onValueChange = { reviewFarmerName = it },
                        label = { Text(if (language == "AR") "اسمك الكريم (مزارع)" else "Your Name", fontSize = 10.sp) },
                        textStyle = TextStyle(fontSize = 11.sp),
                        modifier = Modifier.fillMaxWidth().testTag("review_farmer_name_input"),
                        singleLine = true
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (language == "AR") "التقييم بالنجوم:" else "Overall Rating:",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.DarkGray
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        repeat(5) { index ->
                            val starValue = index + 1
                            IconButton(
                                onClick = { reviewRatingState = starValue },
                                modifier = Modifier.size(24.dp).testTag("select_star_$starValue")
                            ) {
                                Icon(
                                    imageVector = if (starValue <= reviewRatingState) Icons.Default.Star else Icons.Default.StarBorder,
                                    contentDescription = "$starValue Stars",
                                    tint = if (starValue <= reviewRatingState) Color(0xFFFFB300) else Color.Gray,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = reviewCommentState,
                        onValueChange = { reviewCommentState = it },
                        label = { Text(if (language == "AR") "ملاحظاتك وقت الجلسة..." else "Describe consultation experience...", fontSize = 10.sp) },
                        textStyle = TextStyle(fontSize = 11.sp),
                        modifier = Modifier.fillMaxWidth().height(70.dp).testTag("review_comment_input"),
                        maxLines = 3
                    )

                    Button(
                        onClick = {
                            if (reviewCommentState.trim().isEmpty()) {
                                Toast.makeText(
                                    context,
                                    if (language == "AR") "الرجاء كتابة رأيك أو تعليقك أولاً!" else "Please write a comment first!",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                viewModel.submitExpertReview(exp.id, reviewRatingState, reviewCommentState, reviewFarmerName)
                                Toast.makeText(
                                    context,
                                    if (language == "AR") "شكرًا لك! تم تقديم تقييمك للمستشار بنجاح." else "Thank you! Your feedback has been registered.",
                                    Toast.LENGTH_SHORT
                                ).show()
                                reviewCommentState = ""
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().height(36.dp).testTag("submit_review_btn")
                    ) {
                        Text(
                            text = if (language == "AR") "إرسال التقييم" else "Submit Review",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showProfileDialog = false
                        viewModel.startConsultation(exp)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(text = if (language == "AR") "بدء المحادثة" else "Start Chat", fontSize = 11.sp)
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = {
                        viewModel.runIfRegisteredOrAuth {
                            bookingDate = ""
                            bookingTime = ""
                            bookingNote = ""
                            showBookingDialog = true
                        }
                    },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = GreenPrimary),
                    border = BorderStroke(1.dp, GreenPrimary),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(text = if (language == "AR") "حجز موعد" else "Book Slot", fontSize = 11.sp)
                }
            }
        )
    }

    // SCHEDULING BOOKING APPOINTMENT DIALOG
    if (showBookingDialog && expertToProfile != null) {
        val context = LocalContext.current
        val exp = expertToProfile!!
        AlertDialog(
            onDismissRequest = { showBookingDialog = false },
            title = {
                Text(
                    text = if (language == "AR") "حجز موعد جديد" else "Book Consultation",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = (if (language == "AR") "مع المستشار: " else "With specialist: ") + (if (language == "AR") exp.nameAr else exp.nameEn),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary
                    )

                    OutlinedTextField(
                        value = bookingDate,
                        onValueChange = { bookingDate = it },
                        label = { Text(text = if (language == "AR") "التاريخ (مثال: 15 يونيو)" else "Date (e.g., June 15)", fontSize = 11.sp) },
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = GreenPrimary)
                    )

                    OutlinedTextField(
                        value = bookingTime,
                        onValueChange = { bookingTime = it },
                        label = { Text(text = if (language == "AR") "الوقت (مثال: 4:00 مساءً)" else "Time (e.g., 4:00 PM)", fontSize = 11.sp) },
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = GreenPrimary)
                    )

                    OutlinedTextField(
                        value = bookingNote,
                        onValueChange = { bookingNote = it },
                        label = { Text(text = if (language == "AR") "ملاحظات حول مشكلة المزرعة" else "Issue notes for field context", fontSize = 11.sp) },
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 3,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = GreenPrimary)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (bookingDate.trim().isEmpty() || bookingTime.trim().isEmpty()) {
                            Toast.makeText(context, if (language == "AR") "الرجاء تحديد تاريخ ووقت مناسبين" else "Please fill date and time details", Toast.LENGTH_SHORT).show()
                        } else {
                            viewModel.bookAppointment(exp, bookingDate, bookingTime, bookingNote)
                            Toast.makeText(context, if (language == "AR") "تم تأكيد حجز الموعد الاستشاري بنجاح!" else "Consultation slots scheduled successfully!", Toast.LENGTH_LONG).show()
                            showBookingDialog = false
                            showProfileDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                ) {
                    Text(text = if (language == "AR") "تأكيد الحجز" else "Confirm Booking", fontSize = 11.sp)
                }
            },
            dismissButton = {
                TextButton(onClick = { showBookingDialog = false }) {
                    Text(text = if (language == "AR") "إلغاء" else "Cancel", fontSize = 11.sp, color = Color.Gray)
                }
            }
        )
    }

    if (showApplyDialog) {
        val context = LocalContext.current
        AlertDialog(
            onDismissRequest = { showApplyDialog = false },
            title = {
                Text(
                    text = if (language == "AR") "تقديم طلب مستشار معتمد" else "Apply as Certified Advisor",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = if (language == "AR") "أدخل مؤهلاتك المهنية والعملية لمراجعتها من مالك التطبيق:" else "Enter your professional details for application review:",
                        fontSize = 11.sp,
                        color = Color.Gray
                    )

                    OutlinedTextField(
                        value = applyNameEn,
                        onValueChange = { applyNameEn = it },
                        label = { Text("Full Name (English)", fontSize = 11.sp) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("apply_name_en")
                    )

                    OutlinedTextField(
                        value = applyNameAr,
                        onValueChange = { applyNameAr = it },
                        label = { Text("الاسم بالكامل (العربية)", fontSize = 11.sp) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("apply_name_ar")
                    )

                    OutlinedTextField(
                        value = applySpecEn,
                        onValueChange = { applySpecEn = it },
                        label = { Text("Specialty (English)", fontSize = 11.sp) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("apply_spec_en")
                    )

                    OutlinedTextField(
                        value = applySpecAr,
                        onValueChange = { applySpecAr = it },
                        label = { Text("التخصص (العربية)", fontSize = 11.sp) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("apply_spec_ar")
                    )

                    OutlinedTextField(
                        value = applyLocationEn,
                        onValueChange = { applyLocationEn = it },
                        label = { Text("Location (English)", fontSize = 11.sp) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("apply_location_en")
                    )

                    OutlinedTextField(
                        value = applyLocationAr,
                        onValueChange = { applyLocationAr = it },
                        label = { Text("الموقع (العربية)", fontSize = 11.sp) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("apply_location_ar")
                    )

                    OutlinedTextField(
                        value = applyExperience,
                        onValueChange = { applyExperience = it },
                        label = { Text(if (language == "AR") "سنوات الخبرة" else "Years of Experience", fontSize = 11.sp) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth().testTag("apply_experience")
                    )

                    OutlinedTextField(
                        value = applyBioEn,
                        onValueChange = { applyBioEn = it },
                        label = { Text("Short Bio (English)", fontSize = 11.sp) },
                        maxLines = 3,
                        modifier = Modifier.fillMaxWidth().testTag("apply_bio_en")
                    )

                    OutlinedTextField(
                        value = applyBioAr,
                        onValueChange = { applyBioAr = it },
                        label = { Text("نبذة تعريفية (العربية)", fontSize = 11.sp) },
                        maxLines = 3,
                        modifier = Modifier.fillMaxWidth().testTag("apply_bio_ar")
                    )

                    // Avatar Selector Header
                    Text(
                        text = if (language == "AR") "اختر الرمز التعريفي (أفاتار):" else "Select Profile Avatar:",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        val avatarList = listOf("dr_ahmed", "eng_sara", "eng_osman")
                        avatarList.forEach { av ->
                            val isSelected = applyAvatar == av
                            Box(
                                modifier = Modifier
                                    .size(45.dp)
                                    .clip(CircleShape)
                                    .background(if (isSelected) GreenPrimary else Color.LightGray.copy(alpha = 0.5f))
                                    .clickable { applyAvatar = av }
                                    .padding(2.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape)
                                        .background(Color.White)
                                ) {
                                    val iconDrawable = when (av) {
                                        "dr_ahmed" -> Icons.Default.Face
                                        "eng_sara" -> Icons.Default.Face3
                                        else -> Icons.Default.SupportAgent
                                    }
                                    Icon(
                                        imageVector = iconDrawable,
                                        contentDescription = av,
                                        tint = if (isSelected) GreenPrimary else Color.Gray,
                                        modifier = Modifier.align(Alignment.Center).size(24.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val expInt = applyExperience.toIntOrNull() ?: 5
                        if (applyNameEn.isNotBlank() && applyNameAr.isNotBlank() && applySpecEn.isNotBlank() && applySpecAr.isNotBlank()) {
                            viewModel.submitConsultantApplication(
                                nameEn = applyNameEn,
                                nameAr = applyNameAr,
                                specialtyEn = applySpecEn,
                                specialtyAr = applySpecAr,
                                bioEn = applyBioEn,
                                bioAr = applyBioAr,
                                locationEn = applyLocationEn,
                                locationAr = applyLocationAr,
                                experienceYears = expInt,
                                avatar = applyAvatar,
                                asApprovedByOwner = false
                            )
                            Toast.makeText(
                                context,
                                if (language == "AR") "تم تقديم طلب التسجيل بنجاح! بانتظار موافقة مالك التطبيق." else "Application submitted successfully! Awaiting owner review.",
                                Toast.LENGTH_LONG
                            ).show()
                            showApplyDialog = false
                            applyNameEn = ""
                            applyNameAr = ""
                            applySpecEn = ""
                            applySpecAr = ""
                            applyBioEn = ""
                            applyBioAr = ""
                        } else {
                            Toast.makeText(context, if (language == "AR") "يرجى تعبئة جميع الحقول المطلوبة!" else "Please fill all required fields", Toast.LENGTH_SHORT).show()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                    modifier = Modifier.testTag("submit_apply_advisor_btn")
                ) {
                    Text(text = if (language == "AR") "تقديم الطلب" else "Submit Application", fontSize = 11.sp)
                }
            },
            dismissButton = {
                TextButton(onClick = { showApplyDialog = false }) {
                    Text(text = if (language == "AR") "إلغاء" else "Cancel", fontSize = 11.sp, color = Color.Gray)
                }
            }
        )
    }
}

// --- SCREEN 4: ACTIVE ADVISORY CHAT ---
@Composable
fun ChatExpertScreen(viewModel: HawashaViewModel, language: String) {
    val expert by viewModel.activeExpert.collectAsStateWithLifecycle()
    val messages by viewModel.messages.collectAsStateWithLifecycle()
    val chatInput by viewModel.chatInput.collectAsStateWithLifecycle()
    val isLoadingChat by viewModel.isLoadingChat.collectAsStateWithLifecycle()

    // Virtual Call state
    val isInVirtualCall by viewModel.isInVirtualCall.collectAsStateWithLifecycle()
    val callDurationSeconds by viewModel.callDurationSeconds.collectAsStateWithLifecycle()
    val lastCallResponseText by viewModel.lastCallResponseText.collectAsStateWithLifecycle()
    val isCallMuted by viewModel.isCallMuted.collectAsStateWithLifecycle()
    val isSpeakerActive by viewModel.isSpeakerActive.collectAsStateWithLifecycle()

    // Rating / feedback mechanism show state
    var showRatingSheet by remember { mutableStateOf(false) }
    var chosenScore by remember { mutableStateOf(5) }

    if (expert == null) {
        viewModel.navigateTo("experts")
        return
    }

    val exp = expert!!

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Advisor detail Top bar header
            Card(
                shape = RoundedCornerShape(0.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { viewModel.navigateTo("experts") }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back back"
                        )
                    }

                    Spacer(modifier = Modifier.width(4.dp))

                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(GreenSecondary)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Specialist Avatar",
                            tint = GreenPrimary,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .size(24.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (language == "AR") exp.nameAr else exp.nameEn,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF4CAF50))
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (language == "AR") "متاح الآن" else "Online Advisory",
                                fontSize = 9.sp,
                                color = Color.Gray
                            )
                        }
                    }

                    // RATE CTA
                    IconButton(onClick = { showRatingSheet = true }) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Rate Advisor",
                            tint = Color(0xFFFFB300)
                        )
                    }

                    // CALL CTA
                    IconButton(
                        onClick = { viewModel.startVirtualCall(exp) },
                        modifier = Modifier.testTag("start_audio_call")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Call,
                            contentDescription = "Virtual Audio Call",
                            tint = GreenPrimary
                        )
                    }
                }
            }

            // Messages Box
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Intro advisory disclaimer bubble
                item {
                    Card(
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.05f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp)
                    ) {
                        Text(
                            text = if (language == "AR") {
                                "💡 هذه المحادثة مع المستشار مدعومة بالبيانات الميدانية وخوارزميات الذكاء الاصطناعي الزراعي بالسودان لطرح استفسارات التربة والأوبئة في أي وقت."
                            } else {
                                "💡 This advisory session logic is verified by local agronomy guidelines and powered by AI tailored for Sudanese farming conditions."
                            },
                            fontSize = 10.sp,
                            color = GreenPrimary,
                            lineHeight = 13.sp,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }

                items(messages) { msg ->
                    val isUser = msg.sender == "USER"
                    val alignment = if (isUser) Alignment.End else Alignment.Start
                    val bubbleColor = if (isUser) GreenPrimary else Color.LightGray.copy(alpha = 0.2f)
                    val textColor = if (isUser) Color.White else MaterialTheme.colorScheme.onSurface
                    val roundedShape = if (isUser) {
                        RoundedCornerShape(16.dp, 16.dp, 0.dp, 16.dp)
                    } else {
                        RoundedCornerShape(16.dp, 16.dp, 16.dp, 0.dp)
                    }

                    Column(
                        horizontalAlignment = alignment,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Surface(
                            color = bubbleColor,
                            shape = roundedShape,
                            modifier = Modifier.widthIn(max = 280.dp)
                        ) {
                            Text(
                                text = msg.text,
                                color = textColor,
                                fontSize = 13.sp,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                        Text(
                            text = if (isUser) "Me" else (if (language == "AR") exp.nameAr else exp.nameEn),
                            fontSize = 8.sp,
                            color = Color.Gray,
                            modifier = Modifier.padding(top = 2.dp, start = 4.dp, end = 4.dp)
                        )
                    }
                }

                if (isLoadingChat) {
                    item {
                        Column(
                            horizontalAlignment = Alignment.Start,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp)
                        ) {
                            Text(
                                text = Tr.get("chat_loading", language),
                                fontSize = 11.sp,
                                color = GreenPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            LinearProgressIndicator(
                                color = GreenPrimary,
                                modifier = Modifier.width(180.dp)
                            )
                        }
                    }
                }
            }

            // Input bottom tray
            Surface(
                tonalElevation = 6.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                        .navigationBarsPadding()
                        .imePadding(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = chatInput,
                        onValueChange = { viewModel.updateChatInput(it) },
                        placeholder = { Text(text = if (language == "AR") "اسأل الخبير الزراعي..." else "Ask agronomist...", fontSize = 12.sp) },
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("chat_input_field"),
                        maxLines = 3,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GreenPrimary,
                            unfocusedBorderColor = Color.LightGray
                        )
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    IconButton(
                        onClick = { viewModel.sendMessage() },
                        enabled = chatInput.isNotEmpty() && !isLoadingChat,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(if (chatInput.isNotEmpty() && !isLoadingChat) GreenPrimary else Color.LightGray)
                            .testTag("send_chat_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = "Send",
                            tint = Color.White
                        )
                    }
                }
            }
        }

        // VIRTUAL SATELLITE AUDIO CALL INTERFACE OVERLAY
        if (isInVirtualCall) {
            val minutes = callDurationSeconds / 60
            val seconds = callDurationSeconds % 60
            val timeString = String.format("%02d:%02d", minutes, seconds)

            // Animated waveform scale pulse
            val infiniteTransition = rememberInfiniteTransition()
            val pulseScale by infiniteTransition.animateFloat(
                initialValue = 0.8f,
                targetValue = 1.3f,
                animationSpec = infiniteRepeatable(
                    animation = tween(1200, easing = LinearEasing),
                    repeatMode = RepeatMode.Reverse
                )
            )

            val pulseCircle2 by infiniteTransition.animateFloat(
                initialValue = 0.6f,
                targetValue = 1.6f,
                animationSpec = infiniteRepeatable(
                    animation = tween(1600, easing = EaseInOutSine),
                    repeatMode = RepeatMode.Reverse
                )
            )

            Surface(
                color = Color.Black.copy(alpha = 0.95f),
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(enabled = false) {} // block clicks below
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    // Call Status Header
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(top = 40.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(Color.Red)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (language == "AR") "📡 مكالمة استشارية فضائية متصلة" else "📡 SATELLITE CALL CONNECTED",
                                color = Color.White,
                                letterSpacing = 1.5.sp,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 11.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = if (language == "AR") exp.nameAr else exp.nameEn,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp
                        )
                        Text(
                            text = if (language == "AR") exp.specialtyAr else exp.specialtyEn,
                            color = GreenPrimary,
                            fontWeight = FontWeight.Normal,
                            fontSize = 12.sp
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = timeString,
                            color = Color.White.copy(alpha = 0.7f),
                            fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }

                    // Pulsing Avatar Circles
                    Box(
                        modifier = Modifier
                            .size(220.dp)
                            .align(Alignment.CenterHorizontally),
                        contentAlignment = Alignment.Center
                    ) {
                        // Pulse rings
                        Box(
                            modifier = Modifier
                                .size(180.dp)
                                .clip(CircleShape)
                                .background(GreenPrimary.copy(alpha = 0.1f * pulseCircle2))
                        )
                        Box(
                            modifier = Modifier
                                .size(140.dp)
                                .clip(CircleShape)
                                .background(GreenPrimary.copy(alpha = 0.15f * pulseScale))
                        )

                        // Main core
                        Box(
                            modifier = Modifier
                                .size(100.dp)
                                .clip(CircleShape)
                                .background(GreenPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Mic,
                                contentDescription = "Call Mic Active",
                                tint = Color.White,
                                modifier = Modifier.size(44.dp)
                            )
                        }
                    }

                    // Live advice simulated transcription
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp)
                            .heightIn(min = 100.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.1f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(GreenPrimary)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (language == "AR") "🔊 المستشار يتحدث:" else "🔊 Advisory Audio Voice:",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = GreenPrimary
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = lastCallResponseText,
                                color = Color.White,
                                fontSize = 12.sp,
                                lineHeight = 16.sp
                            )
                        }
                    }

                    // Push to talk simulation & mute controls
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = {
                                val defaultPrompt = if (language == "AR") {
                                    "أقترح بعض النصائح السريعة للمجال ${exp.specialtyAr}"
                                } else {
                                    "Suggest quick farming technical guidance for field of ${exp.specialtyEn}"
                                }
                                viewModel.triggerCallVoiceInteraction(defaultPrompt, exp)
                            },
                            shape = RoundedCornerShape(20.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                            modifier = Modifier
                                .width(200.dp)
                                .height(44.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Hearing, contentDescription = "Say", tint = Color.Black)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (language == "AR") "تحدث الآن 💬" else "Speak Now 💬",
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black,
                                    fontSize = 12.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // End Call and toggle rows
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Mute toggle button
                            IconButton(onClick = { viewModel.toggleCallMute() }) {
                                Icon(
                                    imageVector = if (isCallMuted) Icons.Default.MicOff else Icons.Default.Mic,
                                    contentDescription = "Mute",
                                    tint = if (isCallMuted) Color.Red else Color.White,
                                    modifier = Modifier.size(28.dp)
                                )
                            }

                            // Hang up red button
                            IconButton(
                                onClick = { viewModel.endVirtualCall() },
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(CircleShape)
                                    .background(Color.Red)
                                    .testTag("end_audio_call")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CallEnd,
                                    contentDescription = "Hang Up",
                                    tint = Color.White,
                                    modifier = Modifier.size(32.dp)
                                )
                            }

                            // Speaker toggle button
                            IconButton(onClick = { viewModel.toggleSpeaker() }) {
                                Icon(
                                    imageVector = if (isSpeakerActive) Icons.Default.VolumeUp else Icons.Default.VolumeOff,
                                    contentDescription = "Speaker",
                                    tint = if (isSpeakerActive) GreenPrimary else Color.White,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Launches dynamic clock ticking when in call
            LaunchedEffect(isInVirtualCall) {
                while (viewModel.isInVirtualCall.value) {
                    delay(1000)
                    viewModel.updateCallDuration(callDurationSeconds + 1)
                }
            }
        }

        // SLIDABLE / CORNER SHEET FOR ADVISOR RATING SUBMISSION
        if (showRatingSheet) {
            val context = LocalContext.current
            AlertDialog(
                onDismissRequest = { showRatingSheet = false },
                title = {
                    Text(
                        text = if (language == "AR") "تقييم الخبير ومراجعة الخدمة" else "Rate Expert Advisor",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                },
                text = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (language == "AR") {
                                "ساعدنا في الحفاظ على جودة الإرشاد الزراعي بالسودان. قيم استشارة الدكتورة/الدكتور:"
                            } else {
                                "Help keep Sudanese technical advisory standards top. Select score stars:"
                            },
                            textAlign = TextAlign.Center,
                            fontSize = 11.sp,
                            color = Color.DarkGray
                        )

                        Text(
                            text = if (language == "AR") exp.nameAr else exp.nameEn,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = GreenPrimary
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            for (stars in 1..5) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "$stars stars",
                                    tint = if (chosenScore >= stars) Color(0xFFFFB300) else Color.LightGray.copy(alpha = 0.6f),
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clickable { chosenScore = stars }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = when (chosenScore) {
                                1 -> if (language == "AR") "ضعيف 😞" else "Poor 😞"
                                2 -> if (language == "AR") "مقبول 😐" else "Fair 😐"
                                3 -> if (language == "AR") "جيد 🙂" else "Good 🙂"
                                4 -> if (language == "AR") "ممتاز جداً 😃" else "Very Good 😃"
                                5 -> if (language == "AR") "استثنائي رائع 🌟" else "Excellent 🌟"
                                else -> ""
                            },
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 12.sp,
                            color = GreenPrimary
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.rateExpert(exp.id, chosenScore.toDouble())
                            Toast.makeText(context, if (language == "AR") "تم الإرسال! شكراً لتقييمك لمجتمع هبشة زراعية" else "Feedback recorded! Thank you for rating the expert", Toast.LENGTH_SHORT).show()
                            showRatingSheet = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                    ) {
                        Text(text = if (language == "AR") "إرسال التقييم" else "Submit Rating", fontSize = 11.sp)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showRatingSheet = false }) {
                        Text(text = if (language == "AR") "لاحقاً" else "Later", fontSize = 11.sp, color = Color.Gray)
                    }
                }
            )
        }
    }
}

// --- SCREEN 5: POST AD BOARD ---
@Composable
fun PostAdScreen(viewModel: HawashaViewModel, language: String) {
    val title by viewModel.tempTitle.collectAsStateWithLifecycle()
    val price by viewModel.tempPrice.collectAsStateWithLifecycle()
    val cat by viewModel.tempCategory.collectAsStateWithLifecycle()
    val loc by viewModel.tempLocation.collectAsStateWithLifecycle()
    val phone by viewModel.tempPhone.collectAsStateWithLifecycle()
    val desc by viewModel.tempDescription.collectAsStateWithLifecycle()
    val tier by viewModel.tempPromotionalTier.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { viewModel.navigateTo("home") }) {
                Icon(imageVector = Icons.AutoMirrored.Default.ArrowBack, contentDescription = "back")
            }
            Text(
                text = Tr.get("post_title", language),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Text(
            text = Tr.get("post_details", language),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )

        OutlinedTextField(
            value = title,
            onValueChange = { viewModel.tempTitle.value = it },
            label = { Text(text = Tr.get("ad_title_lbl", language), fontSize = 12.sp) },
            placeholder = { Text(text = Tr.get("ad_title_hint", language), fontSize = 11.sp) },
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("form_ad_title"),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = GreenPrimary),
            singleLine = true
        )

        // Dropdown Selection for Category
        Column {
            Text(text = Tr.get("ad_category_lbl", language), fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                val cats = listOf("crops", "livestock", "machinery", "seeds", "services")
                cats.forEach { catId ->
                    val isSelected = cat == catId
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.tempCategory.value = catId },
                        label = { Text(text = catId.uppercase(), fontSize = 10.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = GreenPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }
        }

        OutlinedTextField(
            value = desc,
            onValueChange = { viewModel.tempDescription.value = it },
            label = { Text(text = Tr.get("ad_desc_lbl", language), fontSize = 12.sp) },
            placeholder = { Text(text = Tr.get("ad_desc_hint", language), fontSize = 11.sp) },
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .testTag("form_ad_desc"),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = GreenPrimary),
            maxLines = 4
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedTextField(
                value = price,
                onValueChange = { viewModel.tempPrice.value = it },
                label = { Text(text = if (language == "AR") "السعر (ج.س)" else "Price (SDG)", fontSize = 12.sp) },
                shape = RoundedCornerShape(10.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier
                    .weight(1f)
                    .testTag("form_ad_price"),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = GreenPrimary),
                singleLine = true
            )

            // Location
            OutlinedTextField(
                value = loc,
                onValueChange = { viewModel.tempLocation.value = it },
                label = { Text(text = if (language == "AR") "الولاية / المدينة" else "City State", fontSize = 12.sp) },
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("form_ad_loc"),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = GreenPrimary),
                singleLine = true
            )
        }

        OutlinedTextField(
            value = phone,
            onValueChange = { viewModel.tempPhone.value = it },
            label = { Text(text = Tr.get("ad_phone_lbl", language), fontSize = 12.sp) },
            shape = RoundedCornerShape(10.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("form_ad_phone"),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = GreenPrimary),
            singleLine = true
        )

        // --- IMAGE SELECTION AND PREVIEW SECTION ---
        val selectedImgPath by viewModel.tempImageUrl.collectAsStateWithLifecycle()
        val imageLauncher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri: Uri? ->
            if (uri != null) {
                val savedPath = viewModel.saveSelectedImage(uri)
                if (savedPath.isNotEmpty()) {
                    viewModel.tempImageUrl.value = savedPath
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surface)
                .border(BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.4f)), RoundedCornerShape(12.dp))
                .padding(14.dp)
        ) {
            Text(
                text = Tr.get("upload_image", language),
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))

            if (selectedImgPath.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clip(RoundedCornerShape(8.dp))
                ) {
                    val file = java.io.File(selectedImgPath)
                    AsyncImage(
                        model = file,
                        contentDescription = "Selected Ad Image",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    
                    IconButton(
                        onClick = { viewModel.tempImageUrl.value = "" },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                            .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                            .size(28.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Remove Image",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(8.dp)
                            .background(GreenPrimary.copy(alpha = 0.9f), RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = Tr.get("image_uploaded", language),
                            color = Color.White,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            } else {
                OutlinedButton(
                    onClick = { imageLauncher.launch("image/*") },
                    border = BorderStroke(1.dp, GreenPrimary.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .testTag("upload_image_btn")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(imageVector = Icons.Default.AddPhotoAlternate, contentDescription = "Add Photo", tint = GreenPrimary)
                        Text(
                            text = if (language == "AR") "اضغط لاختيار صورة من المعرض" else "Tap to choose a photo from gallery",
                            color = GreenPrimary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        // Promotion plans selectors
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = Tr.get("promote_tier", language),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            PromotionRatioCard(
                name = Tr.get("plan_free", language),
                cost = "0 ${Tr.get("currency", language)}",
                desc = Tr.get("plan_free_desc", language),
                isSelected = tier == "FREE",
                onSelect = { viewModel.tempPromotionalTier.value = "FREE" }
            )

            PromotionRatioCard(
                name = Tr.get("plan_silver", language),
                cost = "4,500 ${Tr.get("currency", language)}",
                desc = Tr.get("plan_silver_desc", language),
                isSelected = tier == "SILVER",
                onSelect = { viewModel.tempPromotionalTier.value = "SILVER" }
            )

            PromotionRatioCard(
                name = Tr.get("plan_gold", language),
                cost = "8,500 ${Tr.get("currency", language)}",
                desc = Tr.get("plan_gold_desc", language),
                isSelected = tier == "GOLD",
                onSelect = { viewModel.tempPromotionalTier.value = "GOLD" }
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { viewModel.executePublishAd() },
            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("publish_new_ad_btn"),
            enabled = title.isNotEmpty() && price.isNotEmpty() && phone.isNotEmpty()
        ) {
            Text(
                text = Tr.get("publish_now", language),
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun PromotionRatioCard(
    name: String,
    cost: String,
    desc: String,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(if (isSelected) 2.dp else 1.dp, if (isSelected) GreenPrimary else Color.LightGray.copy(alpha = 0.4f)),
        colors = CardDefaults.cardColors(containerColor = if (isSelected) GreenPrimary.copy(alpha = 0.04f) else MaterialTheme.colorScheme.surface),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() }
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = isSelected,
                onClick = onSelect,
                colors = RadioButtonDefaults.colors(selectedColor = GreenPrimary)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = name, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text(text = desc, fontSize = 11.sp, color = Color.Gray, modifier = Modifier.padding(top = 2.dp))
            }
            Text(text = cost, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp, color = GreenPrimary)
        }
    }
}

// --- SCREEN 6: CHECKOUT BOARD ---
@Composable
fun CheckoutScreen(viewModel: HawashaViewModel, language: String) {
    val tier by viewModel.checkoutTier.collectAsStateWithLifecycle()
    val adTitle by viewModel.checkoutAdTitle.collectAsStateWithLifecycle()
    val price by viewModel.checkoutPrice.collectAsStateWithLifecycle()

    var selectedPayment by remember { mutableStateOf("bankak") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { viewModel.navigateTo("post_ad") }) {
                Icon(imageVector = Icons.AutoMirrored.Default.ArrowBack, contentDescription = "back")
            }
            Text(
                text = Tr.get("checkout_title", language),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        // Promotional Tier Upgrading Banner
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF102212)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.WorkspacePremium,
                        contentDescription = "Badge",
                        tint = Color(0xFFFFD700)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (tier == "GOLD") "الباقة الذهبية | GOLD TIER" else "الباقة الفضية | SILVER TIER",
                        color = Color(0xFFFFD700),
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = adTitle,
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = if (tier == "GOLD") "تصدر نتائج البحث لمدة ٣٠ يوماً بالكامل" else "تمييز مميز في السûق الزراعي",
                    color = Color.LightGray,
                    fontSize = 11.sp,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }

        // Benefits Checklist
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            val benefits: List<Pair<androidx.compose.ui.graphics.vector.ImageVector, Pair<String, String>>> = if (tier == "GOLD") {
                listOf(
                    Icons.Default.TrendingUp to ("أولوية ظهور قصوى صدارة البحث" to "Priority Boost 5x"),
                    Icons.Default.CalendarToday to ("تثبيت مدة الإعلان ٣٠ يوماً كاملاً" to "Pinned status 30 Days"),
                    Icons.Default.Verified to ("شارة تاجر ذهبي موثوق لبناء الثقة" to "Gold Buyer Seal and Verified badge")
                )
            } else {
                listOf(
                    Icons.Default.TrendingUp to ("أولوية ظهور مضاعفة ٢×" to "Boost dynamic 2x"),
                    Icons.Default.CalendarToday to ("مدة بقاء وترويج ١٥ يوماً" to "Boost duration 15 Days")
                )
            }

            benefits.forEach { (icon, texts) ->
                val textLabel = if (language == "AR") texts.first else texts.second
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = icon, contentDescription = "check", tint = GreenPrimary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = textLabel, fontSize = 12.sp, color = MaterialTheme.colorScheme.onBackground)
                }
            }
        }

        // Price Invoice Card
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.06f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = if (language == "AR") "إجمالي رسوم الترقية:" else "Total Cost to Boost:", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                Text(
                    text = "${price.toLong()} ${Tr.get("currency", language)}",
                    fontWeight = FontWeight.Black,
                    fontSize = 20.sp,
                    color = GreenPrimary
                )
            }
        }

        // Payment selections
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = Tr.get("choose_payment", language),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )

            // Bankak
            PaymentMethodRow(
                id = "bankak",
                title = Tr.get("bankak", language),
                desc = Tr.get("bankak_desc", language),
                isSelected = selectedPayment == "bankak",
                logoText = "BANKAK",
                logoBg = Color(0xFFE3F2FD),
                logoTextCol = Color(0xFF0D47A1),
                onSelect = { selectedPayment = "bankak" }
            )

            // Fawry
            PaymentMethodRow(
                id = "fawry",
                title = Tr.get("fawry", language),
                desc = Tr.get("fawry_desc", language),
                isSelected = selectedPayment == "fawry",
                logoText = "FAWRY",
                logoBg = Color(0xFFFFF3E0),
                logoTextCol = Color(0xFFE65100),
                onSelect = { selectedPayment = "fawry" }
            )

            // Card
            PaymentMethodRow(
                id = "card",
                title = Tr.get("card", language),
                desc = Tr.get("card_desc", language),
                isSelected = selectedPayment == "card",
                logoText = "CARD",
                logoBg = Color(0xFFECEFF1),
                logoTextCol = Color(0xFF37474F),
                onSelect = { selectedPayment = "card" }
            )
        }

        // Lock Security label
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = Icons.Default.Lock, contentDescription = "secured", tint = Color.Gray, modifier = Modifier.size(12.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = Tr.get("payment_locked", language), fontSize = 10.sp, color = Color.Gray)
        }

        // CTA
        Button(
            onClick = { viewModel.completeCheckoutPayment() },
            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("confirm_payment_btn")
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.Payments, contentDescription = "payments")
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = Tr.get("pay_and_confirm", language), fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }
        }
    }
}

@Composable
fun PaymentMethodRow(
    id: String,
    title: String,
    desc: String,
    isSelected: Boolean,
    logoText: String,
    logoBg: Color,
    logoTextCol: Color,
    onSelect: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(if (isSelected) 2.dp else 1.dp, if (isSelected) GreenPrimary else Color.LightGray.copy(alpha = 0.4f)),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() }
            .testTag("pay_method_$id")
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(logoBg),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = logoText,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    color = logoTextCol
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text(text = desc, fontSize = 10.sp, color = Color.Gray, modifier = Modifier.padding(top = 2.dp))
            }
            RadioButton(
                selected = isSelected,
                onClick = onSelect,
                colors = RadioButtonDefaults.colors(selectedColor = GreenPrimary)
            )
        }
    }
}

// --- SCREEN 7: BILLING PAYMENT SUCCESS ---
@Composable
fun BillingSuccessScreen(viewModel: HawashaViewModel, language: String) {
    val invoicePrice by viewModel.checkoutPrice.collectAsStateWithLifecycle()
    val invoiceTier by viewModel.checkoutTier.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(GreenPrimary.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Success tick",
                tint = GreenPrimary,
                modifier = Modifier.size(48.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = Tr.get("success_title", language),
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            color = GreenPrimary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = Tr.get("success_desc", language),
            fontSize = 13.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Transaction Summary Receipt Box
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = if (language == "AR") "نوع الباقة" else "Boost Tier", fontSize = 11.sp, color = Color.Gray)
                    Text(text = invoiceTier, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = if (language == "AR") "المبلغ المستلم" else "Total Received", fontSize = 11.sp, color = Color.Gray)
                    Text(text = "${invoicePrice.toLong()} SDG", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = GreenPrimary)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = if (language == "AR") "حالة التفعيل" else "Upgrade Status", fontSize = 11.sp, color = Color.Gray)
                    Text(text = if (language == "AR") "نشط ومثبت" else "Boost Pinned", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = { viewModel.navigateTo("my_ads") },
            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("billing_success_to_ads")
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.Stream, contentDescription = "Ads stream", modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = Tr.get("go_to_my_ads", language), fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = { viewModel.navigateTo("home") },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = GreenPrimary),
            border = BorderStroke(1.dp, GreenPrimary),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("billing_success_to_home")
        ) {
            Text(text = Tr.get("back_to_home", language), fontWeight = FontWeight.Bold, fontSize = 13.sp)
        }
    }
}

// --- SCREEN 8: MY ADS & METRICS ---
@Composable
fun MyAdsScreen(viewModel: HawashaViewModel, language: String) {
    val listings by viewModel.listings.collectAsStateWithLifecycle()
    val progress by viewModel.userProgress.collectAsStateWithLifecycle()
    
    var selectedFilterState by remember { mutableStateOf("All") }
    var selectedTrendMetric by remember { mutableStateOf("Views") } // "Views" or "Leads"

    // Dialog state for Editing
    var showEditDialog by remember { mutableStateOf(false) }
    var listingToEdit by remember { mutableStateOf<Listing?>(null) }
    var editTitle by remember { mutableStateOf("") }
    var editDescription by remember { mutableStateOf("") }
    var editPrice by remember { mutableStateOf("") }
    var editCategory by remember { mutableStateOf("") }
    var editLocation by remember { mutableStateOf("") }

    // Sync dialog inputs whenever a listing is selected
    LaunchedEffect(listingToEdit) {
        listingToEdit?.let {
            editTitle = it.title
            editDescription = it.description
            editPrice = it.price.toLong().toString()
            editCategory = it.category
            editLocation = it.location
        }
    }

    // Filter listings belonging to the active user (with friendly fallback for default guest)
    val userListings = remember(listings, progress) {
        listings.filter {
            if (progress.userId == "default_user") {
                // If guest/simulation, show their phone-matched items or demo ones so screen is never empty
                it.phone == progress.phone || it.ownerName == progress.username || it.id in listOf(1, 2, 3, 110, 111, 112) || it.ownerName.contains("Guest", ignoreCase = true)
            } else {
                it.phone == progress.phone || it.ownerName == progress.username
            }
        }
    }

    val filteredListings = remember(userListings, selectedFilterState) {
        when (selectedFilterState) {
            "Active" -> userListings.filter { it.promotionalTier != "INACTIVE" }
            "Inactive" -> userListings.filter { it.promotionalTier == "INACTIVE" }
            else -> userListings
        }
    }

    // Dynamic metrics calculations based on user's listing tiers
    val totalViews = remember(userListings) {
        userListings.sumOf { listing ->
            val base = when (listing.promotionalTier) {
                "GOLD" -> 350
                "SILVER" -> 120
                "INACTIVE" -> 42
                else -> 19
            }
            val variance = (listing.id * 17) % 31
            base + variance
        }
    }

    val totalLeads = remember(userListings) {
        userListings.sumOf { listing ->
            val base = when (listing.promotionalTier) {
                "GOLD" -> 26
                "SILVER" -> 10
                "INACTIVE" -> 3
                else -> 1
            }
            val variance = (listing.id * 7) % 5
            base + variance
        }
    }

    val conversionRate = remember(totalViews, totalLeads) {
        if (totalViews > 0) {
            (totalLeads.toDouble() / totalViews * 100).coerceAtMost(100.0)
        } else {
            0.0
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Row header with analytics title
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (language == "AR") "📊 تحليلات سوق الحواشة والمحاصيل" else "📊 Hawasha Sûq Analytics & Reach",
                fontSize = 15.sp,
                fontWeight = FontWeight.ExtraBold,
                color = GreenPrimary
            )
            Badge(containerColor = GreenPrimary.copy(alpha = 0.12f)) {
                Text(
                    text = if (language == "AR") "${userListings.size} إعلان" else "${userListings.size} Ads Total",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = GreenPrimary,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Grid-like metric row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Card 1: Views
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = if (language == "AR") "👀 إجمالي المشاهدات" else "👀 Total Views",
                        fontSize = 10.sp,
                        color = Color.Gray,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "$totalViews", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "+14%", color = GreenPrimary, fontSize = 9.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }
            }

            // Card 2: Leads / Interest Calls
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = if (language == "AR") "📞 الاتصالات والمشترين" else "📞 Customer Leads",
                        fontSize = 10.sp,
                        color = Color.Gray,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "$totalLeads", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "🔥", fontSize = 10.sp)
                    }
                }
            }

            // Card 3: Conversion rate or Active Boosts
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = if (language == "AR") "📈 محرك الاستجابة" else "📈 Conversion",
                        fontSize = 10.sp,
                        color = Color.Gray,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = String.format("%.1f%%", conversionRate),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Interactive Trends Visualization Canvas
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, GreenPrimary.copy(alpha = 0.15f), RoundedCornerShape(16.dp))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = if (language == "AR") "📈 اتجاهات الوصول الأسبوعي" else "📈 Weekly Reach Performance",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (language == "AR") "تحليل الوصول اليومي لإعلاناتك" else "Daily insights for your posted items",
                            fontSize = 9.sp,
                            color = Color.Gray
                        )
                    }
                    
                    // Metric Selector Chips
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        listOf("Views", "Leads").forEach { metric ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(
                                        if (selectedTrendMetric == metric) GreenPrimary else Color.LightGray.copy(
                                            alpha = 0.15f
                                        )
                                    )
                                    .clickable { selectedTrendMetric = metric }
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = if (metric == "Views") (if (language == "AR") "مشاهدات" else "Views") else (if (language == "AR") "تواصل" else "Leads"),
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (selectedTrendMetric == metric) Color.White else Color.Gray
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Custom Canvas Drawing the Curve Graph
                val trendPoints = remember(selectedTrendMetric, userListings) {
                    val scaleFactor = if (selectedTrendMetric == "Views") 1.2 else 0.12
                    listOf(
                        0.2f * scaleFactor,
                        0.4f * scaleFactor,
                        0.35f * scaleFactor,
                        0.7f * scaleFactor,
                        0.62f * scaleFactor,
                        0.95f * scaleFactor,
                        1.0f * scaleFactor
                    ).map { it.coerceAtMost(1.0).toFloat() }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val width = size.width
                        val height = size.height
                        
                        // Draw grid lines
                        val gridCount = 3
                        for (i in 0..gridCount) {
                            val y = height * i / gridCount
                            drawLine(
                                color = Color.LightGray.copy(alpha = 0.25f),
                                start = androidx.compose.ui.geometry.Offset(0f, y),
                                end = androidx.compose.ui.geometry.Offset(width, y),
                                strokeWidth = 1f
                            )
                        }

                        if (userListings.isNotEmpty()) {
                            // Compute nodes
                            val spacing = width / (trendPoints.size - 1)
                            val points = trendPoints.mapIndexed { idx, value ->
                                androidx.compose.ui.geometry.Offset(idx * spacing, height - (value * height * 0.85f + 10.dp.toPx()))
                            }

                            // Draw Bezier Path
                            val path = androidx.compose.ui.graphics.Path().apply {
                                moveTo(points[0].x, points[0].y)
                                for (i in 1 until points.size) {
                                    val prev = points[i - 1]
                                    val curr = points[i]
                                    val cp1 = androidx.compose.ui.geometry.Offset(prev.x + spacing / 2, prev.y)
                                    val cp2 = androidx.compose.ui.geometry.Offset(curr.x - spacing / 2, curr.y)
                                    cubicTo(cp1.x, cp1.y, cp2.x, cp2.y, curr.x, curr.y)
                                }
                            }

                            // Draw Area Gradient Under Path
                            val fillPath = androidx.compose.ui.graphics.Path().apply {
                                addPath(path)
                                lineTo(width, height)
                                lineTo(0f, height)
                                close()
                            }
                            drawPath(
                                path = fillPath,
                                brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                                    colors = listOf(GreenPrimary.copy(alpha = 0.25f), GreenPrimary.copy(alpha = 0.0f))
                                )
                            )

                            // Draw Main Curve Line
                            drawPath(
                                path = path,
                                color = GreenPrimary,
                                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3.dp.toPx(), cap = androidx.compose.ui.graphics.StrokeCap.Round)
                            )

                            // Draw Node dots
                            points.forEach { pt ->
                                drawCircle(
                                    color = Color.White,
                                    radius = 4.dp.toPx(),
                                    center = pt
                                )
                                drawCircle(
                                    color = GreenPrimary,
                                    radius = 2.5.dp.toPx(),
                                    center = pt
                                )
                            }
                        }
                    }
                }

                // Days X-Axis labels
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    val days = if (language == "AR") {
                        listOf("سَّبْت", "أَحَد", "إِثْنَيْن", "ثُلَاثَاء", "أَرْبِعَاء", "خَمِيس", "جُمُعَة")
                    } else {
                        listOf("Sat", "Sun", "Mon", "Tue", "Wed", "Thu", "Fri")
                    }
                    days.forEach { day ->
                        Text(text = day, fontSize = 8.sp, color = Color.Gray, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Filter chip and active tab controls
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val tabs = listOf(
                "All" to Tr.get("all", language),
                "Active" to Tr.get("active", language),
                "Inactive" to Tr.get("inactive", language)
            )
            tabs.forEach { (stateKey, label) ->
                FilterChip(
                    selected = selectedFilterState == stateKey,
                    onClick = { selectedFilterState = stateKey },
                    label = { Text(text = label, fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = GreenPrimary.copy(alpha = 0.15f),
                        selectedLabelColor = GreenPrimary
                    ),
                    modifier = Modifier.testTag("my_ads_tab_$stateKey")
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Scrollable local list of items
        if (filteredListings.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(imageVector = Icons.Default.Campaign, contentDescription = null, modifier = Modifier.size(42.dp), tint = Color.LightGray)
                    Text(
                        text = if (language == "AR") {
                            if (selectedFilterState == "Inactive") "لا توجد إعلانات مباعة أو غير نشطة." else "ليس لديك أي إعلانات منشورة بعد."
                        } else {
                            if (selectedFilterState == "Inactive") "No sold or inactive listings found." else "You don't have any listings posted yet."
                        },
                        fontSize = 11.sp,
                        color = Color.Gray,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            // Display item list styled perfectly
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                filteredListings.forEach { listing ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.3f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = listing.title,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = listing.category.uppercase() + " • " + listing.location,
                                        fontSize = 9.sp,
                                        color = Color.Gray,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                                Badge(containerColor = if (listing.promotionalTier == "GOLD") Color(0xFFFFD700) else if (listing.promotionalTier == "SILVER") Color(0xFFC0C0C0) else if (listing.promotionalTier == "INACTIVE") Color.Gray.copy(alpha = 0.3f) else GreenSecondary) {
                                    Text(
                                        text = listing.promotionalTier,
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (listing.promotionalTier == "GOLD") Color.Black else if (listing.promotionalTier == "INACTIVE") Color.DarkGray else GreenPrimary,
                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))
                            
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${listing.price.toLong()} SDG",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = GreenPrimary
                                )
                                // Render calculated views specifically for this item cards
                                val itemViews = (listing.id * 17) % 31 + (when (listing.promotionalTier) {
                                    "GOLD" -> 350
                                    "SILVER" -> 120
                                    "INACTIVE" -> 42
                                    else -> 19
                                })
                                Text(
                                    text = "📊 $itemViews views",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color.Gray
                                )
                            }

                            Divider(modifier = Modifier.padding(vertical = 10.dp), color = Color.LightGray.copy(alpha = 0.25f))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Left side: interactive "Edit" button completing the loop!
                                Row {
                                    IconButton(
                                        onClick = {
                                            viewModel.runIfRegisteredOrAuth {
                                                listingToEdit = listing
                                                showEditDialog = true
                                            }
                                        },
                                        modifier = Modifier
                                            .size(32.dp)
                                            .background(GreenPrimary.copy(alpha = 0.08f), RoundedCornerShape(8.dp))
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Edit,
                                            contentDescription = "Edit details",
                                            tint = GreenPrimary,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(6.dp))
                                    IconButton(
                                        onClick = { viewModel.deleteListAd(listing) },
                                        modifier = Modifier
                                            .size(32.dp)
                                            .background(Color.Red.copy(alpha = 0.08f), RoundedCornerShape(8.dp))
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Delete,
                                            contentDescription = "delete",
                                            tint = Color.Red,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                }

                                // Right side: status toggling and boosts
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (listing.promotionalTier == "INACTIVE") {
                                        TextButton(
                                            onClick = { viewModel.reactivateListing(listing) },
                                            colors = ButtonDefaults.textButtonColors(contentColor = GreenPrimary),
                                            contentPadding = PaddingValues(horizontal = 10.dp)
                                        ) {
                                            Icon(imageVector = Icons.Default.Restore, contentDescription = "reactivate", modifier = Modifier.size(14.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(text = if (language == "AR") "إعادة تنشيط" else "Reactivate", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                        }
                                    } else {
                                        TextButton(
                                            onClick = { viewModel.deactivateListing(listing) },
                                            colors = ButtonDefaults.textButtonColors(contentColor = EarthBrown),
                                            contentPadding = PaddingValues(horizontal = 8.dp)
                                        ) {
                                            Icon(imageVector = Icons.Default.CheckCircle, contentDescription = "mark sold", modifier = Modifier.size(14.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(text = if (language == "AR") "تم البيع" else "Mark Sold", fontSize = 11.sp)
                                        }

                                        if (listing.promotionalTier == "FREE") {
                                            Spacer(modifier = Modifier.width(4.dp))
                                            TextButton(
                                                onClick = { viewModel.upgradeExistingAd(listing, "GOLD") },
                                                colors = ButtonDefaults.textButtonColors(contentColor = GreenPrimary),
                                                contentPadding = PaddingValues(horizontal = 8.dp),
                                                modifier = Modifier.background(GreenPrimary.copy(alpha = 0.08f), RoundedCornerShape(8.dp))
                                            ) {
                                                Icon(imageVector = Icons.Default.RocketLaunch, contentDescription = "upgrade", modifier = Modifier.size(12.dp))
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Text(text = if (language == "AR") "ترقية" else "Boost", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Popup Dialog for Editing Listing details
        if (showEditDialog && listingToEdit != null) {
            AlertDialog(
                onDismissRequest = { showEditDialog = false },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(imageVector = Icons.Default.Edit, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(20.dp))
                        Text(
                            text = if (language == "AR") "تعديل تفاصيل الإعلان" else "Edit Listing Details",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                text = {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = editTitle,
                            onValueChange = { editTitle = it },
                            label = { Text(if (language == "AR") "عنوان الإعلان" else "Ad Title") },
                            modifier = Modifier.fillMaxWidth().testTag("edit_ad_title_input"),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GreenPrimary,
                                unfocusedBorderColor = Color.LightGray
                            )
                        )

                        OutlinedTextField(
                            value = editDescription,
                            onValueChange = { editDescription = it },
                            label = { Text(if (language == "AR") "الوصف التفصيلي" else "Detailed Description") },
                            modifier = Modifier.fillMaxWidth().testTag("edit_ad_desc_input"),
                            shape = RoundedCornerShape(10.dp),
                            minLines = 3,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GreenPrimary,
                                unfocusedBorderColor = Color.LightGray
                            )
                        )

                        OutlinedTextField(
                            value = editPrice,
                            onValueChange = { editPrice = it.filter { c -> c.isDigit() } },
                            label = { Text(if (language == "AR") "السعر (SDG)" else "Price (SDG)") },
                            modifier = Modifier.fillMaxWidth().testTag("edit_ad_price_input"),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GreenPrimary,
                                unfocusedBorderColor = Color.LightGray
                            )
                        )

                        // Category selection
                        Text(
                            text = if (language == "AR") "التصنيف" else "Category",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                        val categories = listOf("crops", "livestock", "machinery", "seeds", "services", "land")
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val chunkedCategories = categories.take(3) // Split or flow-chip simple representation
                            chunkedCategories.forEach { cat ->
                                filterChipMini(
                                    selected = editCategory == cat,
                                    label = cat.uppercase(),
                                    onClick = { editCategory = cat }
                                )
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val chunkedCategories = categories.drop(3)
                            chunkedCategories.forEach { cat ->
                                filterChipMini(
                                    selected = editCategory == cat,
                                    label = cat.uppercase(),
                                    onClick = { editCategory = cat }
                                )
                            }
                        }

                        // Region Sudanese selection
                        Text(
                            text = if (language == "AR") "الموقع بالسودان" else "Sudan Location",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                        val statesList = listOf("Khartoum", "Gezira", "Al Qadarif", "River Nile", "Kassala")
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            statesList.take(3).forEach { loc ->
                                filterChipMini(
                                    selected = editLocation.contains(loc, ignoreCase = true),
                                    label = loc,
                                    onClick = { editLocation = "$loc, Sudan" }
                                )
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            statesList.drop(3).forEach { loc ->
                                filterChipMini(
                                    selected = editLocation.contains(loc, ignoreCase = true),
                                    label = loc,
                                    onClick = { editLocation = "$loc, Sudan" }
                                )
                            }
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            val priceVal = editPrice.toDoubleOrNull() ?: (listingToEdit?.price ?: 0.0)
                            listingToEdit?.let {
                                viewModel.updateListingDetails(
                                    id = it.id,
                                    title = editTitle.trim(),
                                    description = editDescription.trim(),
                                    price = priceVal,
                                    category = editCategory,
                                    location = editLocation
                                )
                            }
                            showEditDialog = false
                            listingToEdit = null
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.testTag("save_ad_changes_button")
                    ) {
                        Text(text = if (language == "AR") "حفظ التعديلات" else "Save Changes", color = Color.White)
                    }
                },
                dismissButton = {
                    TextButton(onClick = {
                        showEditDialog = false
                        listingToEdit = null
                    }) {
                        Text(text = if (language == "AR") "إلغاء" else "Cancel", color = Color.Gray)
                    }
                },
                shape = RoundedCornerShape(16.dp),
                containerColor = MaterialTheme.colorScheme.surface
            )
        }
    }
}

@Composable
fun filterChipMini(selected: Boolean, label: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(if (selected) GreenPrimary.copy(alpha = 0.15f) else Color.LightGray.copy(alpha = 0.12f))
            .border(1.dp, if (selected) GreenPrimary else Color.Transparent, RoundedCornerShape(6.dp))
            .clickable { onClick() }
            .padding(horizontal = 8.dp, vertical = 6.dp)
    ) {
        Text(text = label, fontSize = 8.sp, fontWeight = FontWeight.Bold, color = if (selected) GreenPrimary else Color.DarkGray)
    }
}

// --- SCREEN 9: SUDAN LABOR OPENINGS / CAREERS ---
@Composable
fun CareersScreen(viewModel: HawashaViewModel, language: String) {
    val context = LocalContext.current
    val progress by viewModel.userProgress.collectAsStateWithLifecycle()
    val customJobsList by viewModel.customJobs.collectAsStateWithLifecycle()
    val customEventsList by viewModel.customEvents.collectAsStateWithLifecycle()

    var selectedTab by remember { mutableIntStateOf(0) }

    val proposals by viewModel.submittedProposals.collectAsStateWithLifecycle()

    var showProposalDialog by remember { mutableStateOf(false) }
    var activeJobForProposal by remember { mutableStateOf<JobOpportunity?>(null) }
    var proposalWageInput by remember { mutableStateOf("") }
    var proposalWageUnit by remember { mutableStateOf("month") } // month or day
    var proposalStartDate by remember { mutableStateOf("Immediate | فوري") }
    var proposalText by remember { mutableStateOf("") }
    var proposalSkills by remember { mutableStateOf(listOf("Irrigation Control", "Harvesting", "Tractor Mechanics", "Soil Fertilization", "Ploughing")) }
    var selectedProposalSkills by remember { mutableStateOf(setOf<String>()) }
    var editingProposalId by remember { mutableStateOf<String?>(null) }
    var proposalExperienceYears by remember { mutableIntStateOf(2) }
    var proposalContactPreference by remember { mutableStateOf("WhatsApp") }
    var customSkillInput by remember { mutableStateOf("") }
    var proposalCvName by remember { mutableStateOf<String?>(null) }
    var proposalCvUri by remember { mutableStateOf<String?>(null) }
    var isUploadingCv by remember { mutableStateOf(false) }
    var showCvReaderName by remember { mutableStateOf<String?>(null) }
    var showCvReaderUri by remember { mutableStateOf<String?>(null) }

    val fileLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: android.net.Uri? ->
        if (uri != null) {
            isUploadingCv = true
            var fileName = "Attached_CV.pdf"
            try {
                context.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
                    if (cursor.moveToFirst()) {
                        val nameIndex = cursor.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME)
                        if (nameIndex != -1) {
                            fileName = cursor.getString(nameIndex)
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            // Add a brief delayed execution to show interactive loading progress
            android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                proposalCvName = fileName
                proposalCvUri = uri.toString()
                isUploadingCv = false
                Toast.makeText(context, if (language == "AR") "تم إرفاق السيرة الذاتية بنجاح!" else "CV attached successfully!", Toast.LENGTH_SHORT).show()
            }, 800)
        }
    }

    var selectedJobForDetail by remember { mutableStateOf<JobOpportunity?>(null) }
    var selectedEventForDetail by remember { mutableStateOf<CommunityEvent?>(null) }
    
    // Search & Filter State
    var jobQuery by remember { mutableStateOf("") }
    var eventQuery by remember { mutableStateOf("") }
    var selectedRegion by remember { mutableStateOf("All") }
    var selectedEventType by remember { mutableStateOf("All") }
    var selectedJobType by remember { mutableStateOf("All") }

    // Add forms visibility state
    var showAddJobForm by remember { mutableStateOf(false) }
    var showAddEventForm by remember { mutableStateOf(false) }

    // Job Form values
    var newJobTitle by remember { mutableStateOf("") }
    var newJobDesc by remember { mutableStateOf("") }
    var newJobLocation by remember { mutableStateOf("Gezira") }
    var newJobPhone by remember { mutableStateOf("") }

    // Event Form values
    var newEvtTitle by remember { mutableStateOf("") }
    var newEvtDesc by remember { mutableStateOf("") }
    var newEvtDateLoc by remember { mutableStateOf("") }
    var newEvtType by remember { mutableStateOf("WORKSHOP") }

    val allJobs = remember(customJobsList) {
        viewModel.defaultJobs + customJobsList.filter { it.isApproved }
    }

    val allEvents = remember(customEventsList) {
        viewModel.defaultEvents + customEventsList.filter { it.isApproved }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Top Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = { viewModel.navigateTo("home") },
                    modifier = Modifier.testTag("back_button")
                ) {
                    Icon(imageVector = Icons.AutoMirrored.Default.ArrowBack, contentDescription = "back")
                }
                Text(
                    text = if (language == "AR") "الفرص والفعاليات السودانية" else "Sudan Hub: Jobs & Events",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Tab Row
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color.Transparent,
            contentColor = GreenPrimary
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = {
                    Text(
                        text = if (language == "AR") "فرص العمل الزراعية" else "Agri Jobs",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                },
                modifier = Modifier.testTag("tab_jobs")
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = {
                    Text(
                        text = if (language == "AR") "الفعاليات المجتمعية" else "Community Events",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                },
                modifier = Modifier.testTag("tab_events")
            )
            Tab(
                selected = selectedTab == 2,
                onClick = { selectedTab = 2 },
                text = {
                    Text(
                        text = if (language == "AR") "عروضي وطلباتي" else "My Proposals",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                },
                modifier = Modifier.testTag("tab_my_proposals")
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (selectedTab == 0) {
            // --- JOBS TAB ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (language == "AR") "الفرص المتاحة بالسودان" else "Available Openings in Sudan",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = GreenPrimary
                )
                TextButton(
                    onClick = { showAddJobForm = !showAddJobForm },
                    colors = ButtonDefaults.textButtonColors(contentColor = GreenPrimary),
                    modifier = Modifier.testTag("toggle_add_job_btn")
                ) {
                    Icon(
                        imageVector = if (showAddJobForm) Icons.Default.Close else Icons.Default.Add,
                        contentDescription = "Post job icon",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (showAddJobForm) {
                            if (language == "AR") "إغلاق" else "Close"
                        } else {
                            if (language == "AR") "أضف فرصة عمل" else "+ Post a Job"
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Inline Form to Post a Job Opportunity
            AnimatedVisibility(visible = showAddJobForm) {
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                        .border(1.dp, GreenPrimary.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = if (language == "AR") "نشر فرصة عمل زراعية جديدة" else "Post a New Agri Job Opportunity",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = GreenPrimary
                        )

                        OutlinedTextField(
                            value = newJobTitle,
                            onValueChange = { newJobTitle = it },
                            label = { Text(if (language == "AR") "مسمى الوظيفة" else "Job Title") },
                            placeholder = { Text("e.g. Field Supervisor") },
                            modifier = Modifier.fillMaxWidth().testTag("job_title_input"),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = newJobDesc,
                            onValueChange = { newJobDesc = it },
                            label = { Text(if (language == "AR") "وصف العمل والمميزات" else "Job Description & Benefits") },
                            modifier = Modifier.fillMaxWidth().testTag("job_desc_input"),
                            minLines = 2
                        )

                        // Location Selection
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                    text = if (language == "AR") "المنطقة" else "Region",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            val regionsList = listOf("Gezira", "Al Qadarif", "Kassala", "Khartoum", "Kordofan")
                            Row(
                                modifier = Modifier.horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                regionsList.forEach { reg ->
                                    FilterChip(
                                        selected = newJobLocation == reg,
                                        onClick = { newJobLocation = reg },
                                        label = { Text(reg, fontSize = 10.sp) }
                                    )
                                }
                            }
                        }

                        OutlinedTextField(
                            value = newJobPhone,
                            onValueChange = { newJobPhone = it },
                            label = { Text(if (language == "AR") "رقم الهاتف للاتصال" else "Contact Phone") },
                            placeholder = { Text("e.g. +249912345678") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("job_phone_input")
                        )

                        Button(
                            onClick = {
                                if (newJobTitle.isNotBlank() && newJobDesc.isNotBlank() && newJobPhone.isNotBlank()) {
                                    viewModel.postNewJob(
                                        title = newJobTitle,
                                        description = newJobDesc,
                                        location = newJobLocation,
                                        phone = newJobPhone
                                    )
                                    // Clear form & hide
                                    newJobTitle = ""
                                    newJobDesc = ""
                                    newJobPhone = ""
                                    showAddJobForm = false
                                    Toast.makeText(
                                        context,
                                        if (language == "AR") "تم إضافة فرصة العمل بنجاح!" else "Job Opportunity posted successfully!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                } else {
                                    Toast.makeText(
                                        context,
                                        if (language == "AR") "الرجاء تعبئة جميع الحقول!" else "Please fill all fields!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                            modifier = Modifier.fillMaxWidth().height(40.dp).testTag("submit_job_btn")
                        ) {
                            Text(text = if (language == "AR") "نشر الوظيفة الآن" else "Publish Opportunity", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Search Bar for Jobs
            OutlinedTextField(
                value = jobQuery,
                onValueChange = { jobQuery = it },
                placeholder = { Text(if (language == "AR") "ابحث عن وظيفة..." else "Search for a job opportunity...") },
                leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = "Search Jobs") },
                modifier = Modifier.fillMaxWidth().testTag("search_jobs_input"),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Region Filters
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val filterRegions = listOf("All", "Gezira", "Al Qadarif", "Kassala", "Khartoum", "Kordofan")
                filterRegions.forEach { reg ->
                    val isSelected = selectedRegion == reg
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedRegion = reg },
                        label = {
                            Text(
                                text = if (reg == "All") (if (language == "AR") "كل الولايات" else "All Regions") else reg,
                                fontSize = 11.sp
                            )
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Job Type Filters
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val filterTypes = listOf(
                    Pair("All", if (language == "AR") "كل العقود" else "All Types"),
                    Pair("Seasonal", if (language == "AR") "موسمي" else "Seasonal"),
                    Pair("Full-Time", if (language == "AR") "دوام كامل" else "Full-Time"),
                    Pair("Contract", if (language == "AR") "عقد مؤقت" else "Contract")
                )
                filterTypes.forEach { pair ->
                    val typeValue = pair.first
                    val typeLabel = pair.second
                    val isSelected = selectedJobType == typeValue
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedJobType = typeValue },
                        label = {
                            Text(
                                text = typeLabel,
                                fontSize = 11.sp
                            )
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Filter jobs based on query, region, and job type
            val filteredJobs = remember(allJobs, jobQuery, selectedRegion, selectedJobType) {
                allJobs.filter { job ->
                    val matchesQuery = job.title.contains(jobQuery, ignoreCase = true) || job.description.contains(jobQuery, ignoreCase = true)
                    val matchesRegion = selectedRegion == "All" || job.location.equals(selectedRegion, ignoreCase = true)
                    val generatedType = if (job.title.contains("Harvester", ignoreCase = true) || job.title.contains("جاني", ignoreCase = true) || job.title.contains("Driver", ignoreCase = true) || job.title.contains("سائق", ignoreCase = true)) "Seasonal"
                               else if (job.title.contains("Supervisor", ignoreCase = true) || job.title.contains("مشرف", ignoreCase = true) || job.title.contains("Manager", ignoreCase = true) || job.title.contains("مدير", ignoreCase = true)) "Full-Time"
                               else "Contract"
                    val matchesType = selectedJobType == "All" || selectedJobType.equals(generatedType, ignoreCase = true)
                    matchesQuery && matchesRegion && matchesType
                }
            }

            if (filteredJobs.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize().weight(1f), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(imageVector = Icons.Default.Work, contentDescription = "No jobs", tint = Color.Gray, modifier = Modifier.size(48.dp))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (language == "AR") "لا توجد فرص عمل مطابقة للبحث." else "No agricultural jobs found.",
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    }
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    items(filteredJobs) { job ->
                        val alreadyApplied = progress.appliedJobs.split(",").contains(job.id)
                        val computedType = if (job.title.contains("Harvester", ignoreCase = true) || job.title.contains("جاني", ignoreCase = true) || job.title.contains("Driver", ignoreCase = true) || job.title.contains("سائق", ignoreCase = true)) {
                            if (language == "AR") "موسمي" else "Seasonal"
                        } else if (job.title.contains("Supervisor", ignoreCase = true) || job.title.contains("مشرف", ignoreCase = true) || job.title.contains("Manager", ignoreCase = true) || job.title.contains("مدير", ignoreCase = true)) {
                            if (language == "AR") "دوام كامل" else "Full-Time"
                        } else {
                            if (language == "AR") "عقد مؤقت" else "Contract"
                        }
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, Color.LightGray.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                                .clickable { selectedJobForDetail = job }
                                .testTag("job_item_${job.id}")
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = job.title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.padding(top = 4.dp),
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Icon(imageVector = Icons.Default.LocationOn, contentDescription = "Region", tint = GreenPrimary, modifier = Modifier.size(12.dp))
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Text(
                                                    text = "${job.location} | Sudan",
                                                    fontSize = 11.sp,
                                                    color = Color.Gray,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                            
                                            // Job Type Badge
                                            Badge(
                                                containerColor = when (computedType) {
                                                    "Seasonal", "موسمي" -> Color(0xFFFFF3E0)
                                                    "Full-Time", "دوام كامل" -> Color(0xFFE8F5E9)
                                                    else -> Color(0xFFE3F2FD)
                                                },
                                                contentColor = when (computedType) {
                                                    "Seasonal", "موسمي" -> Color(0xFFE65100)
                                                    "Full-Time", "دوام كامل" -> Color(0xFF2E7D32)
                                                    else -> Color(0xFF1565C0)
                                                }
                                            ) {
                                                Text(
                                                    text = computedType,
                                                    fontSize = 9.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                    }
                                    if (job.isCustom) {
                                        Badge(containerColor = GreenSecondary) {
                                            Text(
                                                text = if (language == "AR") "نشاط محلي" else "Community Posted",
                                                fontSize = 8.sp,
                                                color = GreenPrimary,
                                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }

                                Text(
                                    text = job.description,
                                    fontSize = 12.sp,
                                    color = Color.DarkGray,
                                    modifier = Modifier.padding(top = 8.dp)
                                )

                                Spacer(modifier = Modifier.height(14.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "${job.phone}",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Color.Gray
                                        )
                                        IconButton(
                                            onClick = {
                                                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                                    type = "text/plain"
                                                    putExtra(Intent.EXTRA_SUBJECT, job.title)
                                                    putExtra(Intent.EXTRA_TEXT, "${job.title}\n${job.description}\n${job.location}\nHawasha Agri Hub Sudan | Contact: ${job.phone}")
                                                }
                                                context.startActivity(Intent.createChooser(shareIntent, "Share Job via"))
                                            },
                                            modifier = Modifier.size(36.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Share,
                                                contentDescription = "Share job opportunities",
                                                tint = GreenPrimary,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }

                                    Button(
                                        onClick = {
                                            viewModel.runIfRegisteredOrAuth {
                                                activeJobForProposal = job
                                                proposalWageInput = ""
                                                proposalText = ""
                                                selectedProposalSkills = emptySet()
                                                editingProposalId = null
                                                proposalExperienceYears = 2
                                                proposalContactPreference = "WhatsApp"
                                                proposalCvName = null
                                                proposalCvUri = null
                                                showProposalDialog = true
                                            }
                                        },
                                        enabled = !alreadyApplied,
                                        shape = RoundedCornerShape(8.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = GreenPrimary,
                                            disabledContainerColor = Color.Gray.copy(alpha = 0.3f)
                                        ),
                                        modifier = Modifier.height(36.dp).widthIn(min = 100.dp).testTag("apply_job_btn_${job.id}"),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp)
                                    ) {
                                        Text(
                                            text = if (alreadyApplied) {
                                                if (language == "AR") "تم تقديم الطلب" else "Applied"
                                            } else {
                                                if (language == "AR") "التقديم الآن" else "Apply Now"
                                            },
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

        } else if (selectedTab == 1) {
            // --- EVENTS TAB ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (language == "AR") "الفعاليات الزراعيه والمحليات" else "Agricultural Local Events",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = GreenPrimary
                )
                TextButton(
                    onClick = { showAddEventForm = !showAddEventForm },
                    colors = ButtonDefaults.textButtonColors(contentColor = GreenPrimary),
                    modifier = Modifier.testTag("toggle_add_event_btn")
                ) {
                    Icon(
                        imageVector = if (showAddEventForm) Icons.Default.Close else Icons.Default.Add,
                        contentDescription = "Post event icon",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (showAddEventForm) {
                            if (language == "AR") "إغلاق" else "Close"
                        } else {
                            if (language == "AR") "خطط لفعالية" else "+ Host Event"
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Inline Form to Host an Event
            AnimatedVisibility(visible = showAddEventForm) {
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                        .border(1.dp, GreenPrimary.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = if (language == "AR") "نشر تفاصيل فعالية أو ندوة زراعية" else "Host an Agricultural Event",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = GreenPrimary
                        )

                        OutlinedTextField(
                            value = newEvtTitle,
                            onValueChange = { newEvtTitle = it },
                            label = { Text(if (language == "AR") "عنوان الفعالية" else "Event Title") },
                            placeholder = { Text("e.g. Sudan Agricultural Expo") },
                            modifier = Modifier.fillMaxWidth().testTag("event_title_input"),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = newEvtDesc,
                            onValueChange = { newEvtDesc = it },
                            label = { Text(if (language == "AR") "الوصف والمحاور" else "Description") },
                            modifier = Modifier.fillMaxWidth().testTag("event_desc_input"),
                            minLines = 2
                        )

                        OutlinedTextField(
                            value = newEvtDateLoc,
                            onValueChange = { newEvtDateLoc = it },
                            label = { Text(if (language == "AR") "التاريخ والموقع" else "Date & Location") },
                            placeholder = { Text("e.g. 5 Nov - Shendi") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("event_date_loc_input")
                        )

                        // Event Type Choice
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = if (language == "AR") "نوع الفاعلية" else "Event Category",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                            val typesList = listOf("WORKSHOP", "SEMINAR", "AUCTION", "FORUM", "TRAINING")
                            Row(
                                modifier = Modifier.horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                typesList.forEach { category ->
                                    FilterChip(
                                        selected = newEvtType == category,
                                        onClick = { newEvtType = category },
                                        label = { Text(category, fontSize = 9.sp) }
                                    )
                                }
                            }
                        }

                        Button(
                            onClick = {
                                if (newEvtTitle.isNotBlank() && newEvtDesc.isNotBlank() && newEvtDateLoc.isNotBlank()) {
                                    viewModel.postNewEvent(
                                        title = newEvtTitle,
                                        description = newEvtDesc,
                                        dateLocation = newEvtDateLoc,
                                        type = newEvtType
                                    )
                                    newEvtTitle = ""
                                    newEvtDesc = ""
                                    newEvtDateLoc = ""
                                    showAddEventForm = false
                                    Toast.makeText(
                                        context,
                                        if (language == "AR") "تم إضافة الفعالية بنجاح!" else "Event scheduled successfully!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                } else {
                                    Toast.makeText(
                                        context,
                                        if (language == "AR") "يرجى تعبئة الحقول المطلوبة!" else "Please fill standard info!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                            modifier = Modifier.fillMaxWidth().height(40.dp).testTag("submit_event_btn")
                        ) {
                            Text(text = if (language == "AR") "نشر وإشعار الأعضاء" else "Publish Event", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Dynamic Carousel of Featured/Official Trainings and Workshops
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = if (language == "AR") "ورش عمل وندوات مميزة 🌿" else "Featured Agri-Workshops & Seminars 🌿",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = GreenPrimary,
                modifier = Modifier.padding(vertical = 4.dp)
            )
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
            ) {
                // Official ones are those that are not custom
                val featuredList = allEvents.filter { !it.isCustom && (it.type == "WORKSHOP" || it.type == "SEMINAR" || it.type == "TRAINING") }
                items(featuredList) { workshop ->
                    Card(
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.08f)),
                        modifier = Modifier
                            .width(220.dp)
                            .clickable { selectedEventForDetail = workshop }
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Badge(containerColor = GreenPrimary.copy(alpha = 0.2f), contentColor = GreenPrimary) {
                                    Text(text = workshop.type, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = Color(0xFFFBC02D), modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(2.dp))
                                    Text(text = "Verified", fontSize = 8.sp, color = GreenPrimary, fontWeight = FontWeight.SemiBold)
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = workshop.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(10.dp))
                                Spacer(modifier = Modifier.width(2.dp))
                                Text(text = workshop.dateLocation, fontSize = 9.sp, color = Color.Gray, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }
                }
            }

            // My RSVP'd registered events schedule
            val rsvpedEvents = remember(allEvents, progress.appliedEvents) {
                val rsvpIds = progress.appliedEvents.split(",").filter { it.isNotEmpty() }
                allEvents.filter { rsvpIds.contains(it.id) }
            }
            if (rsvpedEvents.isNotEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))
                Card(
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.15f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Event, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (language == "AR") "جدولي المحجوز للفعاليات (${rsvpedEvents.size})" else "My RSVP'd Schedule (${rsvpedEvents.size})",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = GreenPrimary
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.horizontalScroll(rememberScrollState())
                        ) {
                            rsvpedEvents.forEach { ev ->
                                Box(
                                    modifier = Modifier
                                        .background(Color.White, RoundedCornerShape(6.dp))
                                        .border(0.5.dp, GreenPrimary.copy(alpha = 0.2f), RoundedCornerShape(6.dp))
                                        .clickable { selectedEventForDetail = ev }
                                        .padding(horizontal = 8.dp, vertical = 6.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(imageVector = Icons.Default.Check, contentDescription = "Registered", tint = Color(0xFF2E7D32), modifier = Modifier.size(10.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = ev.title.take(16) + if (ev.title.length > 16) "..." else "",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Color.DarkGray
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Search Bar for Events
            OutlinedTextField(
                value = eventQuery,
                onValueChange = { eventQuery = it },
                placeholder = { Text(if (language == "AR") "ابحث عن فعاليات ومحاضرات..." else "Search for a community event...") },
                leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = "Search Events") },
                modifier = Modifier.fillMaxWidth().testTag("search_events_input"),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Event Type Filter
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val filterTypes = listOf("All", "WORKSHOP", "SEMINAR", "AUCTION", "FORUM", "TRAINING")
                filterTypes.forEach { type ->
                    val isSelected = selectedEventType == type
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedEventType = type },
                        label = {
                            Text(
                                text = if (type == "All") (if (language == "AR") "الكل" else "All") else type,
                                fontSize = 11.sp
                            )
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Filter Events lists
            val filteredEvents = remember(allEvents, eventQuery, selectedEventType) {
                allEvents.filter { event ->
                    val matchesQuery = event.title.contains(eventQuery, ignoreCase = true) || event.description.contains(eventQuery, ignoreCase = true)
                    val matchesType = selectedEventType == "All" || event.type.equals(selectedEventType, ignoreCase = true)
                    matchesQuery && matchesType
                }
            }

            if (filteredEvents.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize().weight(1f), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(imageVector = Icons.Default.Event, contentDescription = "No events", tint = Color.Gray, modifier = Modifier.size(48.dp))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (language == "AR") "لا توجد فعاليات مسجلة حالياً." else "No agricultural events scheduled.",
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    }
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    items(filteredEvents) { event ->
                        val hasRegistered = progress.appliedEvents.split(",").contains(event.id)
                        val badgeColor = when (event.type) {
                            "WORKSHOP" -> Color(0xFF2E7D32)
                            "SEMINAR" -> Color(0xFFFF9100)
                            "AUCTION" -> Color(0xFFD32F2F)
                            "FORUM" -> Color(0xFF0288D1)
                            else -> Color(0xFF7B1FA2)
                        }

                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, Color.LightGray.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                                .clickable { selectedEventForDetail = event }
                                .testTag("event_item_${event.id}")
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Badge(containerColor = badgeColor) {
                                        Text(
                                            text = event.type,
                                            color = Color.White,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                    if (event.isCustom) {
                                        Badge(containerColor = GreenSecondary) {
                                            Text(
                                                text = if (language == "AR") "مضاف بواسطة العضو" else "Member Hosted",
                                                fontSize = 8.sp,
                                                color = GreenPrimary,
                                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(text = event.title, fontWeight = FontWeight.Bold, fontSize = 14.sp)

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(top = 4.dp)
                                ) {
                                    Icon(imageVector = Icons.Default.CalendarToday, contentDescription = "Date", tint = Color.Gray, modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = event.dateLocation,
                                        fontSize = 11.sp,
                                        color = Color.Gray
                                    )
                                }

                                Text(
                                    text = event.description,
                                    fontSize = 12.sp,
                                    color = Color.DarkGray,
                                    modifier = Modifier.padding(top = 8.dp)
                                )

                                Spacer(modifier = Modifier.height(14.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Button(
                                        onClick = {
                                            viewModel.registerForEvent(event.id)
                                            Toast.makeText(
                                                context,
                                                if (language == "AR") "تم تسجيل حضورك في الفعالية بنجاح!" else "Registered for community event!",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        },
                                        enabled = !hasRegistered,
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = GreenPrimary,
                                            disabledContainerColor = Color.Gray.copy(alpha = 0.3f)
                                        ),
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.weight(1f).height(36.dp).testTag("register_event_btn_${event.id}")
                                    ) {
                                        Text(
                                            text = if (hasRegistered) {
                                                if (language == "AR") "تم التسجيل والاشتراك" else "Registered"
                                            } else {
                                                if (language == "AR") "تسجيل حضور / RSVP" else "Register / RSVP"
                                            },
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                    }

                                    IconButton(
                                        onClick = {
                                            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                                type = "text/plain"
                                                putExtra(Intent.EXTRA_SUBJECT, event.title)
                                                putExtra(Intent.EXTRA_TEXT, "${event.title}\n${event.description}\nLocation/Date: ${event.dateLocation}\nHawasha Agri Events Platform Sudan")
                                            }
                                            context.startActivity(Intent.createChooser(shareIntent, "Share Event via"))
                                        },
                                        modifier = Modifier.size(36.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Share,
                                            contentDescription = "Share event",
                                            tint = GreenPrimary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            // --- MY PROPOSALS TAB ---
            MyProposalsView(viewModel, language, proposals) { prop ->
                editingProposalId = prop.id
                activeJobForProposal = JobOpportunity(
                    id = prop.jobId,
                    title = prop.jobTitle,
                    description = prop.proposalText,
                    location = "Sudan",
                    phone = prop.applicantPhone
                )
                val cleanWage = prop.proposedWage.substringBefore(" SDG")
                proposalWageInput = cleanWage
                proposalWageUnit = if (prop.proposedWage.contains("day")) "day" else "month"
                proposalStartDate = prop.startDate
                proposalText = prop.proposalText
                selectedProposalSkills = prop.selectedSkills.toSet()
                proposalExperienceYears = prop.experienceYears
                proposalContactPreference = prop.contactPreference
                proposalCvName = prop.cvFileName
                proposalCvUri = prop.cvFileUri
                showProposalDialog = true
            }
        }

        // --- SUBMIT PROPOSAL DIALOG ---
        if (showProposalDialog && activeJobForProposal != null) {
            val job = activeJobForProposal!!
            AlertDialog(
                onDismissRequest = {
                    showProposalDialog = false
                    activeJobForProposal = null
                    editingProposalId = null
                    proposalCvName = null
                    proposalCvUri = null
                    isUploadingCv = false
                },
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                         Icon(
                            imageVector = Icons.Default.Work,
                            contentDescription = null,
                            tint = GreenPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = if (editingProposalId != null) {
                                if (language == "AR") "تعديل عرض العمل الحالي" else "Update Sent Proposal"
                            } else {
                                if (language == "AR") "إرسال عرض مهني للوظيفة" else "Send Career Proposal"
                            },
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                text = {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Job brief card
                        Card(
                            shape = RoundedCornerShape(8.dp),
                            colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.05f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(text = job.title, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = GreenPrimary)
                                Text(text = "${job.location} | Sudan", fontSize = 10.sp, color = Color.Gray)
                            }
                        }

                        // Applicant info review
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = if (language == "AR") "بيانات المتقدم (تُسحب تلقائياً من بطاقتك)" else "Applicant Info (Auto-loaded)",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Gray
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = progress.username, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                                Text(text = progress.phone, fontSize = 11.sp, color = Color.Gray)
                            }
                        }

                        Divider(color = Color.LightGray.copy(alpha = 0.3f))

                        // Years of Experience Slider
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (language == "AR") "سنوات الخبرة في القطاع الزراعي" else "Years of Agricultural Experience",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.DarkGray
                                )
                                Text(
                                    text = "$proposalExperienceYears " + (if (language == "AR") "سنوات" else "Years"),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = GreenPrimary
                                )
                            }
                            Slider(
                                value = proposalExperienceYears.toFloat(),
                                onValueChange = { proposalExperienceYears = it.toInt() },
                                valueRange = 0f..15f,
                                steps = 14,
                                colors = SliderDefaults.colors(
                                    thumbColor = GreenPrimary,
                                    activeTrackColor = GreenPrimary,
                                    inactiveTrackColor = Color.LightGray.copy(alpha = 0.5f)
                                ),
                                modifier = Modifier.fillMaxWidth().testTag("experience_years_slider")
                            )
                        }

                        // Contact Preference
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = if (language == "AR") "وسيلة التواصل المفضلة للرد" else "Preferred Contact Channel",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.DarkGray
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                val contactChannels = listOf("WhatsApp", "Phone Call", "In-App Chat")
                                contactChannels.forEach { mode ->
                                    val localizedMode = when (mode) {
                                        "WhatsApp" -> if (language == "AR") "واتساب" else "WhatsApp"
                                        "Phone Call" -> if (language == "AR") "مكالمة هاتفية" else "Phone Call"
                                        else -> if (language == "AR") "محادثة التطبيق" else "In-App Chat"
                                    }
                                    filterChipMini(
                                        selected = proposalContactPreference == mode,
                                        label = localizedMode,
                                        onClick = { proposalContactPreference = mode }
                                    )
                                }
                            }
                        }

                        Divider(color = Color.LightGray.copy(alpha = 0.3f))

                        // CV / Professional Resume Attachment
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = if (language == "AR") "أرفق السيرة الذاتية (C.V)" else "Curriculum Vitae (C.V) Attachment",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.DarkGray
                            )
                            Spacer(modifier = Modifier.height(4.dp))

                            if (isUploadingCv) {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Column(
                                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        CircularProgressIndicator(
                                            color = GreenPrimary,
                                            modifier = Modifier.size(24.dp),
                                            strokeWidth = 2.dp
                                        )
                                        Text(
                                            text = if (language == "AR") "جاري إرفاق وتوثيق السيرة الذاتية..." else "Attaching & running security scan...",
                                            fontSize = 10.sp,
                                            color = Color.Gray
                                        )
                                    }
                                }
                            } else if (proposalCvName == null) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(72.dp)
                                        .background(Color.Gray.copy(alpha = 0.05f), RoundedCornerShape(8.dp))
                                        .border(
                                            width = 1.dp,
                                            color = GreenPrimary.copy(alpha = 0.4f),
                                            shape = RoundedCornerShape(8.dp)
                                        )
                                        .clickable { fileLauncher.launch("*/*") }
                                        .testTag("cv_picker_box"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        modifier = Modifier.padding(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Description,
                                            contentDescription = "Upload CV",
                                            tint = GreenPrimary,
                                            modifier = Modifier.size(24.dp)
                                        )
                                        Column {
                                            Text(
                                                text = if (language == "AR") "اضغط لإرفاق سيرة ذاتية (PDF / صور)" else "Click to attach CV (PDF / DOCX / Image)",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = Color.DarkGray
                                            )
                                            Text(
                                                text = if (language == "AR") "الحد الأقصى ١٠ ميجابايت • اتصال مشفر" else "Max 10MB • Secured cloud scanning",
                                                fontSize = 9.sp,
                                                color = Color.Gray
                                            )
                                        }
                                    }
                                }
                            } else {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.04f)),
                                    border = BorderStroke(1.dp, GreenPrimary.copy(alpha = 0.2f)),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Description,
                                                contentDescription = "CV file",
                                                tint = GreenPrimary,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Column {
                                                Text(
                                                    text = proposalCvName!!,
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Color.DarkGray,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                                Text(
                                                    text = if (language == "AR") "مرفق ومؤمن ✓" else "Attached & Verified ✓",
                                                    fontSize = 9.sp,
                                                    color = GreenPrimary,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }

                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            TextButton(
                                                onClick = {
                                                    showCvReaderName = proposalCvName
                                                    showCvReaderUri = proposalCvUri
                                                },
                                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
                                                colors = ButtonDefaults.textButtonColors(contentColor = GreenPrimary),
                                                modifier = Modifier.height(30.dp).testTag("preview_cv_btn")
                                            ) {
                                                Text(text = if (language == "AR") "عرض" else "View", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                            }

                                            IconButton(
                                                onClick = {
                                                    proposalCvName = null
                                                    proposalCvUri = null
                                                },
                                                modifier = Modifier.size(24.dp).testTag("detach_cv_btn")
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Rounded.Close,
                                                    contentDescription = "Remove CV",
                                                    tint = Color.Red,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Divider(color = Color.LightGray.copy(alpha = 0.3f))

                        // Proposed Wage Input
                        Text(
                            text = if (language == "AR") "الأجر أو الراتب المقترح لدراستك" else "Proposed Wage / Payment",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.DarkGray
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = proposalWageInput,
                                onValueChange = { proposalWageInput = it },
                                placeholder = { Text("e.g. 120,000") },
                                label = { Text(if (language == "AR") "القيمة بالأرقام" else "Value (SDG)") },
                                singleLine = true,
                                modifier = Modifier.weight(1f).testTag("proposal_wage_input"),
                                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = GreenPrimary)
                            )

                            // Month vs Day unit
                            Row {
                                filterChipMini(
                                    selected = proposalWageUnit == "month",
                                    label = if (language == "AR") "شهري" else "Month",
                                    onClick = { proposalWageUnit = "month" }
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                filterChipMini(
                                    selected = proposalWageUnit == "day",
                                    label = if (language == "AR") "يومي" else "Day",
                                    onClick = { proposalWageUnit = "day" }
                                )
                            }
                        }

                        // Estimated Start Date Choice
                        Text(
                            text = if (language == "AR") "موعد بدء العمل المتوقع" else "Expected Start Date",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.DarkGray
                        )
                        val startDates = listOf("Immediate | فوري", "Within a Week | خلال أسبوع", "custom")
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            startDates.forEach { dateOpt ->
                                filterChipMini(
                                    selected = proposalStartDate == dateOpt,
                                    label = if (dateOpt == "custom") (if (language == "AR") "محدد لاحقاً" else "Flexible") else dateOpt,
                                    onClick = { proposalStartDate = dateOpt }
                                )
                            }
                        }

                        Divider(color = Color.LightGray.copy(alpha = 0.3f))

                        // Cover note drafting assist
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (language == "AR") "تفاصيل عرضك وخبرتك" else "Cover Letter & Intent Details",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.DarkGray
                                )
                                Text(
                                    text = "${proposalText.length}/350",
                                    fontSize = 9.sp,
                                    color = if (proposalText.length > 350) Color.Red else Color.Gray
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            
                            // Smart draft helpers
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                TextButton(
                                    onClick = {
                                        val skillsText = if (selectedProposalSkills.isEmpty()) {
                                            (if (language == "AR") "العمليات الزراعية المتكاملة" else "general agri operations")
                                        } else {
                                            selectedProposalSkills.joinToString(if (language == "AR") "، " else ", ")
                                        }
                                        proposalText = if (language == "AR") {
                                            "أهلاً بكم، وددت التقديم لوظيفتكم الموقرة كـ (${job.title}). أمتلك بفضل الله $proposalExperienceYears سنوات من الخبرة الميدانية وحصد جودة الإنتاج، لاسيما بمهارات: $skillsText. حريص على تقديم نموذج عمل مشرف وملتزم بالكامل."
                                        } else {
                                            "Greetings, I would like to submit my proposal for (${job.title}). I possess $proposalExperienceYears years of robust, physical field experience including $skillsText. Highly committed to farming standards, product output quality and diligent work."
                                        }
                                    },
                                    colors = ButtonDefaults.textButtonColors(contentColor = GreenPrimary),
                                    modifier = Modifier.weight(1f).height(32.dp),
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Icon(imageVector = Icons.Default.Star, contentDescription = null, modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(text = if (language == "AR") "صياغة احترافية ✨" else "Pro Pitch ✨", fontSize = 10.sp)
                                }

                                TextButton(
                                    onClick = {
                                        val skillsText = if (selectedProposalSkills.isEmpty()) {
                                            (if (language == "AR") "إتقان المهام المطلوبة" else "general labor")
                                        } else {
                                            selectedProposalSkills.joinToString(if (language == "AR") "، " else ", ")
                                        }
                                        proposalText = if (language == "AR") {
                                            "مستعد للبدء كـ (${job.title}). خبرتي $proposalExperienceYears سنوات متخصصة في $skillsText. أبحث عن فرص رائدة ومنتج متميز ملتزم."
                                        } else {
                                            "Ready for immediate placement as (${job.title}). Bringing over $proposalExperienceYears years of dedicated expertise in $skillsText. Highly motivated, punctual and adaptive in nature."
                                        }
                                    },
                                    colors = ButtonDefaults.textButtonColors(contentColor = GreenPrimary),
                                    modifier = Modifier.weight(1f).height(32.dp),
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Icon(imageVector = Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(text = if (language == "AR") "مسودة سريعة ⚡" else "Quick Draft ⚡", fontSize = 10.sp)
                                }
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            OutlinedTextField(
                                value = proposalText,
                                onValueChange = { if (it.length <= 400) proposalText = it },
                                placeholder = { Text(if (language == "AR") "اكتب مؤهلاتك أو حددها باستخدام أزرار المساعد الذكي أعلاه..." else "Briefly explain your suitability or experience. Use the Smart helpers above to auto-draft...") },
                                label = { Text(if (language == "AR") "تفاصيل العرض والمؤهلات" else "Proposal Details / Cover Note") },
                                maxLines = 4,
                                modifier = Modifier.fillMaxWidth().testTag("proposal_text_input"),
                                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = GreenPrimary)
                            )
                        }

                        // Skills Selection Chips
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = if (language == "AR") "المهارات المهنية المحددة" else "Select Professional Skills",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.DarkGray
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                proposalSkills.forEach { s ->
                                    val isSelected = selectedProposalSkills.contains(s)
                                    filterChipMini(
                                        selected = isSelected,
                                        label = s,
                                        onClick = {
                                            selectedProposalSkills = if (isSelected) {
                                                selectedProposalSkills - s
                                            } else {
                                                selectedProposalSkills + s
                                            }
                                        }
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            // Custom Skill Adder
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                OutlinedTextField(
                                    value = customSkillInput,
                                    onValueChange = { customSkillInput = it },
                                    placeholder = { Text(if (language == "AR") "أضف مهارة مخصصة..." else "Add custom skill...") },
                                    singleLine = true,
                                    modifier = Modifier.weight(1f).height(48.dp).testTag("custom_skill_input"),
                                    textStyle = TextStyle(fontSize = 11.sp),
                                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = GreenPrimary)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                IconButton(
                                    onClick = {
                                        val trimmed = customSkillInput.trim()
                                        if (trimmed.isNotEmpty() && !proposalSkills.contains(trimmed)) {
                                            proposalSkills = proposalSkills + trimmed
                                            selectedProposalSkills = selectedProposalSkills + trimmed
                                        }
                                        customSkillInput = ""
                                    },
                                    modifier = Modifier.testTag("add_custom_skill_btn")
                                ) {
                                    Icon(imageVector = Icons.Default.Add, contentDescription = "Add Skill", tint = GreenPrimary)
                                }
                            }
                        }

                        // Real-time financial summary Breakdown
                        if (proposalWageInput.isNotBlank()) {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.04f)),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = if (language == "AR") "شروط المستحقات المقترحة:" else "Total Financial Terms:",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Gray
                                    )
                                    Text(
                                        text = "${proposalWageInput} SDG / ${if (proposalWageUnit == "month") (if (language == "AR") "شهر" else "Month") else (if (language == "AR") "يومي" else "Day")}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = GreenPrimary
                                    )
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (proposalWageInput.isBlank() || proposalText.isBlank()) {
                                Toast.makeText(context, if (language == "AR") "الرجاء تعبئة حقول السعر والوصف!" else "Please provide wage and cover details!", Toast.LENGTH_SHORT).show()
                            } else {
                                val fullWage = "${proposalWageInput} SDG/${proposalWageUnit}"
                                if (editingProposalId != null) {
                                    viewModel.updateJobProposal(
                                        proposalId = editingProposalId!!,
                                        proposedWage = fullWage,
                                        startDate = proposalStartDate,
                                        proposalText = proposalText.trim(),
                                        selectedSkills = selectedProposalSkills.toList(),
                                        experienceYears = proposalExperienceYears,
                                        contactPreference = proposalContactPreference,
                                        cvFileName = proposalCvName,
                                        cvFileUri = proposalCvUri
                                    )
                                    Toast.makeText(context, if (language == "AR") "تم تحديث عرضك بنجاح!" else "Proposal updated successfully!", Toast.LENGTH_SHORT).show()
                                } else {
                                    viewModel.submitJobProposal(
                                        jobId = job.id,
                                        jobTitle = job.title,
                                        applicantName = progress.username,
                                        applicantPhone = progress.phone,
                                        proposedWage = fullWage,
                                        startDate = proposalStartDate,
                                        proposalText = proposalText.trim(),
                                        selectedSkills = selectedProposalSkills.toList(),
                                        experienceYears = proposalExperienceYears,
                                        contactPreference = proposalContactPreference,
                                        cvFileName = proposalCvName,
                                        cvFileUri = proposalCvUri
                                    )
                                    Toast.makeText(context, if (language == "AR") "تم إرسال عرضك المهني بنجاح!" else "Proposal sent securely to employer!", Toast.LENGTH_SHORT).show()
                                }
                                showProposalDialog = false
                                activeJobForProposal = null
                                editingProposalId = null
                                proposalCvName = null
                                proposalCvUri = null
                                isUploadingCv = false
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.testTag("submit_proposal_confirm_btn")
                    ) {
                        Text(
                            text = if (editingProposalId != null) {
                                if (language == "AR") "حفظ التعديلات" else "Save Changes"
                            } else {
                                if (language == "AR") "أرسل العرض" else "Submit Proposal"
                            },
                            color = Color.White
                        )
                    }
                },
                dismissButton = {
                    TextButton(onClick = {
                        showProposalDialog = false
                        activeJobForProposal = null
                        editingProposalId = null
                        proposalCvName = null
                        proposalCvUri = null
                        isUploadingCv = false
                    }) {
                        Text(text = if (language == "AR") "إلغاء" else "Cancel", color = Color.Gray)
                    }
                },
                shape = RoundedCornerShape(16.dp),
                containerColor = MaterialTheme.colorScheme.surface
            )
        }
    }

    // --- CV DOCUMENT VIEWER DIALOG ---
    if (showCvReaderUri != null) {
        AlertDialog(
            onDismissRequest = {
                showCvReaderUri = null
                showCvReaderName = null
            },
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Description,
                        contentDescription = null,
                        tint = GreenPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                    Column {
                        Text(
                            text = if (language == "AR") "مستعرض السيرة الذاتية" else "CV Document Vault",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = showCvReaderName ?: "CV.pdf",
                            fontSize = 10.sp,
                            color = Color.Gray,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .border(1.dp, Color.LightGray.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                        .background(Color.White)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // CV Top Header block
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(GreenPrimary.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = progress.username.take(2).uppercase(),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = GreenPrimary
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = progress.username,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = Color.Black
                        )
                        Text(
                            text = progress.phone,
                            fontSize = 10.sp,
                            color = Color.Gray
                        )
                    }

                    Divider(color = Color.LightGray.copy(alpha = 0.4f))

                    // Simulated Profile Description
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = if (language == "AR") "الملخص المهني • Summary" else "Professional Summary",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = GreenPrimary
                        )
                        Text(
                            text = if (language == "AR") 
                                "مهندس وخبير زراعي متخصص في تخطيط المحاصيل، تحسين شبكات الري، وقيادة فرق العمل الحقلية في السودان لحماية وتعزيز الإنتاجية الزراعية."
                            else 
                                "Dedicated agricultural practitioner specializing in crop coordination, modern irrigation regulation, and leading farm operations to optimize productivity across Sudan.",
                            fontSize = 10.sp,
                            color = Color.DarkGray,
                            lineHeight = 14.sp
                        )
                    }

                    // Simulated Skills & Expertise list
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = if (language == "AR") "الخبرات والمهارات الحقلية" else "Field Skills & Expertise",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = GreenPrimary
                        )
                        val skillsList = if (language == "AR") {
                            listOf("توجيه الحاصدات وصيانتها", "تنظيم معدلات تدفق مياه الري", "إدارة العمليات ومكافحة الآفات", "اللغة الإنجليزية بطلاقة")
                        } else {
                            listOf("Harvesting machinery calibration", "Irrigation water flow optimization", "Pest control & soil fertility oversight", "Bilingual proficiency")
                        }
                        skillsList.forEach { skill ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(text = "•", color = GreenPrimary, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                Text(text = skill, fontSize = 10.sp, color = Color.DarkGray)
                            }
                        }
                    }

                    // Security scan badge
                    Card(
                        colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.05f)),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = GreenPrimary,
                                modifier = Modifier.size(12.dp)
                            )
                            Text(
                                text = if (language == "AR") "تم التحقق من الوثيقة بأمان عبر سحابة هواشة ✓" else "Document verified via Hawasha Security Scan ✓",
                                fontSize = 8.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = GreenPrimary
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showCvReaderUri = null
                        showCvReaderName = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(text = if (language == "AR") "إغلاق المستعرض" else "Close Preview")
                }
            },
            shape = RoundedCornerShape(16.dp),
            containerColor = MaterialTheme.colorScheme.surface
        )
    }

    // --- CAREERS EVENTS & JOBS DETAIL DIALOGS ---
    if (selectedJobForDetail != null) {
        val job = selectedJobForDetail!!
        val alreadyApplied = progress.appliedJobs.split(",").contains(job.id)
        AlertDialog(
            onDismissRequest = { selectedJobForDetail = null },
            title = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Work,
                        contentDescription = null,
                        tint = GreenPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = if (language == "AR") "تفاصيل فرصة العمل" else "Job Opportunity Details",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = job.title,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "${job.location} | Sudan",
                            fontSize = 12.sp,
                            color = Color.Gray,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))

                    Text(
                        text = if (language == "AR") "وصف الوظيفة والمميزات:" else "Job Description & Responsibilities:",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = job.description,
                        fontSize = 12.sp,
                        color = Color.DarkGray,
                        lineHeight = 17.sp
                    )

                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Phone,
                            contentDescription = null,
                            tint = GreenPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                        Column {
                            Text(
                                text = if (language == "AR") "جهة الاتصال المباشر" else "Direct Contact Phone",
                                fontSize = 10.sp,
                                color = Color.Gray
                            )
                            Text(
                                text = job.phone,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    if (job.isCustom) {
                        Box(
                            modifier = Modifier
                                .background(GreenSecondary, RoundedCornerShape(8.dp))
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = if (language == "AR") "مضافة بواسطة المجتمع المحلي" else "Posted by local community member",
                                fontSize = 10.sp,
                                color = GreenPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val uriHandler = androidx.compose.ui.platform.LocalUriHandler.current
                    OutlinedButton(
                        onClick = {
                            try {
                                uriHandler.openUri("tel:${job.phone}")
                            } catch (e: Exception) {
                                Toast.makeText(context, "Cannot place call directly: ${job.phone}", Toast.LENGTH_SHORT).show()
                            }
                        },
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = GreenPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f).height(38.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = if (language == "AR") "اتصل" else "Call", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = {
                            viewModel.runIfRegisteredOrAuth {
                                selectedJobForDetail = null
                                activeJobForProposal = job
                                proposalWageInput = ""
                                proposalText = ""
                                selectedProposalSkills = emptySet()
                                editingProposalId = null
                                proposalExperienceYears = 2
                                proposalContactPreference = "WhatsApp"
                                proposalCvName = null
                                proposalCvUri = null
                                showProposalDialog = true
                            }
                        },
                        enabled = !alreadyApplied,
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f).height(38.dp).testTag("detail_apply_btn_${job.id}")
                    ) {
                        Text(
                            text = if (alreadyApplied) {
                                if (language == "AR") "تم التقديم" else "Applied"
                            } else {
                                if (language == "AR") "تقديم عرض" else "Apply"
                            },
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedJobForDetail = null }) {
                    Text(text = if (language == "AR") "إلغاء" else "Cancel", color = Color.Gray)
                }
            },
            shape = RoundedCornerShape(16.dp),
            containerColor = MaterialTheme.colorScheme.surface
        )
    }
}

@Composable
fun AccountScreen(viewModel: HawashaViewModel, language: String) {
    val progress by viewModel.userProgress.collectAsStateWithLifecycle()
    val customJobs by viewModel.customJobs.collectAsStateWithLifecycle()
    val customEvents by viewModel.customEvents.collectAsStateWithLifecycle()

    val allListings by viewModel.listings.collectAsStateWithLifecycle()
    val allServiceRequests by viewModel.serviceRequests.collectAsStateWithLifecycle()

    val myListings = remember(allListings, progress) {
        allListings.filter {
            it.phone == progress.phone || 
            it.ownerName.trim().equals(progress.username.trim(), ignoreCase = true)
        }
    }

    val myServiceRequests = remember(allServiceRequests, progress) {
        allServiceRequests.filter {
            it.phone == progress.phone || 
            it.requesterName.trim().equals(progress.username.trim(), ignoreCase = true)
        }
    }

    val allJobs = remember(customJobs) { viewModel.defaultJobs + customJobs }
    val allEvents = remember(customEvents) { viewModel.defaultEvents + customEvents }

    val registeredEventIds = remember(progress.appliedEvents) {
        progress.appliedEvents.split(",").filter { it.isNotEmpty() }.toSet()
    }
    val registeredEvents = remember(allEvents, registeredEventIds) {
        allEvents.filter { it.id in registeredEventIds }
    }

    val appliedJobIds = remember(progress.appliedJobs) {
        progress.appliedJobs.split(",").filter { it.isNotEmpty() }.toSet()
    }
    val appliedJobs = remember(allJobs, appliedJobIds) {
        allJobs.filter { job -> job.id in appliedJobIds }
    }

    // Edit profile dialog states
    var showEditProfileDialog by remember { mutableStateOf(false) }
    var showDeleteAccountDialog by remember { mutableStateOf(false) }
    var showAppInfoDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }
    
    // Expandable accordion states for listings
    var isAdsExpanded by remember { mutableStateOf(false) }
    var isServicesExpanded by remember { mutableStateOf(false) }
    var isJobsExpanded by remember { mutableStateOf(false) }
    var isEventsExpanded by remember { mutableStateOf(false) }

    var editUsername by remember { mutableStateOf(progress.username) }
    var editPhone by remember { mutableStateOf(progress.phone) }
    var editLocation by remember { mutableStateOf(progress.location) }
    var editSpecialization by remember { mutableStateOf(progress.farmSpecialization) }
    var editSizeFeddans by remember { mutableStateOf(progress.farmSizeFeddans.toString()) }

    // Edit listing dialog states
    var editingListing by remember { mutableStateOf<Listing?>(null) }
    var editListingTitle by remember { mutableStateOf("") }
    var editListingDesc by remember { mutableStateOf("") }
    var editListingPrice by remember { mutableStateOf("") }
    var editListingCategory by remember { mutableStateOf("") }
    var editListingLocation by remember { mutableStateOf("") }

    val context = androidx.compose.ui.platform.LocalContext.current

    // Synchronize edits when dialog is triggered or progress state resets
    LaunchedEffect(showEditProfileDialog, progress) {
        if (showEditProfileDialog) {
            editUsername = progress.username
            editPhone = progress.phone
            editLocation = progress.location
            editSpecialization = progress.farmSpecialization
            editSizeFeddans = progress.farmSizeFeddans.toString()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // HEADER ROW
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = Tr.get("account", language),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = GreenPrimary
            )
            
            // Language badge indicator
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(30.dp))
                    .background(GreenPrimary.copy(alpha = 0.1f))
                    .clickable { viewModel.toggleLanguage() }
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(imageVector = Icons.Default.Language, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(14.dp))
                    Text(
                        text = if (language == "AR") "العربية" else "English",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary
                    )
                }
            }
        }

        // --- ARTISTIC PROFILE HERO BANNER CONTAINER ---
        val cardBgGradient = if (progress.accountTier == "GOLD") {
            androidx.compose.ui.graphics.Brush.linearGradient(colors = listOf(Color(0xFFFFF9E6), Color(0xFFFFF2CC), Color(0xFFFFE599)))
        } else if (progress.accountTier == "SILVER") {
            androidx.compose.ui.graphics.Brush.linearGradient(colors = listOf(Color(0xFFF3F4F6), Color(0xFFE5E7EB), Color(0xFFD1D5DB)))
        } else {
            androidx.compose.ui.graphics.Brush.linearGradient(colors = listOf(GreenSecondary.copy(alpha = 0.6f), GreenSecondary, GreenSecondary.copy(alpha = 0.8f)))
        }

        Card(
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cardBgGradient)
                    .padding(20.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Profile Image placeholder surrounded by status rings
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(90.dp)
                            .clip(CircleShape)
                            .background(
                                color = when (progress.accountTier) {
                                    "GOLD" -> Color(0xFFFFD700).copy(alpha = 0.2f)
                                    "SILVER" -> Color.LightGray.copy(alpha = 0.2f)
                                    else -> GreenPrimary.copy(alpha = 0.1f)
                                }
                            )
                            .border(
                                width = 3.dp,
                                color = when (progress.accountTier) {
                                    "GOLD" -> Color(0xFFFFD700)
                                    "SILVER" -> Color(0xFF9CA3AF)
                                    else -> GreenPrimary
                                },
                                shape = CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "Avatar picture",
                            tint = when (progress.accountTier) {
                                "GOLD" -> Color(0xFFB38600)
                                "SILVER" -> Color(0xFF4B5563)
                                else -> GreenPrimary
                            },
                            modifier = Modifier.size(76.dp)
                        )
                    }

                    Text(
                        text = progress.username,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.Black
                    )

                    // Verification Badge depending on plan level
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(30.dp))
                            .background(
                                color = when (progress.accountTier) {
                                    "GOLD" -> Color(0xFFFFF2CC)
                                    "SILVER" -> Color(0xFFF3F4F6)
                                    else -> GreenPrimary.copy(alpha = 0.15f)
                                }
                            )
                            .border(
                                width = 1.dp,
                                color = when (progress.accountTier) {
                                    "GOLD" -> Color(0xFFFFD700)
                                    "SILVER" -> Color(0xFFBDC3C7)
                                    else -> GreenPrimary.copy(alpha = 0.4f)
                                },
                                shape = RoundedCornerShape(30.dp)
                            )
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = when (progress.accountTier) {
                                    "GOLD" -> Icons.Default.WorkspacePremium
                                    "SILVER" -> Icons.Default.Stars
                                    else -> Icons.Default.Verified
                                },
                                contentDescription = "verified",
                                tint = when (progress.accountTier) {
                                    "GOLD" -> Color(0xFFD4AF37)
                                    "SILVER" -> Color(0xFF7F8C8D)
                                    else -> GreenPrimary
                                },
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = when (progress.accountTier) {
                                    "GOLD" -> if (language == "AR") "التاجـر الذهبي VIP 👑" else "Gold Premium Merchant 👑"
                                    "SILVER" -> if (language == "AR") "المزارع الفضي المميّز ✨" else "Silver Premium Farmer ✨"
                                    else -> if (language == "AR") "عضو حواشــة الأساسي 🌱" else "Basic Hawasha Farmer 🌱"
                                },
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = when (progress.accountTier) {
                                    "GOLD" -> Color(0xFF8A6D00)
                                    "SILVER" -> Color(0xFF374151)
                                    else -> GreenPrimary
                                }
                            )
                        }
                    }
                }
            }
        }

        // --- SECTION: SYSTEM STATISTICS COUNTER PANEL ---
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = if (language == "AR") "📊 ملخص نشاطي وحصاد البيانات" else "📊 My Active Activity Metrics",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Stat 1: Ads
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(GreenPrimary.copy(alpha = 0.05f))
                            .clickable { isAdsExpanded = true }
                            .padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "${myListings.size}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = GreenPrimary
                        )
                        Text(
                            text = if (language == "AR") "معروضات المعرض" else "My Ads",
                            fontSize = 9.sp,
                            color = Color.DarkGray,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Stat 2: Service Requests
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFFFF9E6))
                            .clickable { isServicesExpanded = true }
                            .padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "${myServiceRequests.size}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFFC59B00)
                        )
                        Text(
                            text = if (language == "AR") "طلبات الخدمات" else "Requests",
                            fontSize = 9.sp,
                            color = Color.DarkGray,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Stat 3: Jobs
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFE8EAF6))
                            .clickable { isJobsExpanded = true }
                            .padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "${appliedJobs.size}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF3F51B5)
                        )
                        Text(
                            text = if (language == "AR") "الوظائف المتقدم لها" else "Jobs Applied",
                            fontSize = 9.sp,
                            color = Color.DarkGray,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Stat 4: Events
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFFBE9E7))
                            .clickable { isEventsExpanded = true }
                            .padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "${registeredEvents.size}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFFD84315)
                        )
                        Text(
                            text = if (language == "AR") "الفعاليات المسجلة" else "Events Signed",
                            fontSize = 9.sp,
                            color = Color.DarkGray,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

        // --- MODERN SUDANESE AGRICULTURAL DIGITAL ID CARD ---
        Card(
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.5.dp, GreenPrimary.copy(alpha = 0.35f)),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                // Header of ID Card
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(
                            imageVector = Icons.Default.ContactMail,
                            contentDescription = null,
                            tint = GreenPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Column {
                            Text(
                                text = if (language == "AR") "🌾 بطاقة المزارع الرقمية بالسودان" else "🌾 Sudanese Farmer Digital ID",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = GreenPrimary
                            )
                            Text(
                                text = if (language == "AR") "معتمدة من منصة حواشة الزراعية" else "Verified by Hawasha Agritech Node",
                                fontSize = 9.sp,
                                color = Color.Gray
                            )
                        }
                    }
                    
                    // Quick edit button
                    IconButton(
                        onClick = { viewModel.runIfRegisteredOrAuth { showEditProfileDialog = true } },
                        modifier = Modifier
                            .size(36.dp)
                            .background(GreenPrimary.copy(alpha = 0.1f), RoundedCornerShape(10.dp))
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Edit Profile",
                            tint = GreenPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                Divider(color = Color.LightGray.copy(alpha = 0.3f))

                // Farmer identity parameters
                val infoItems = listOf(
                    Triple(Icons.Default.Person, if (language == "AR") "اسم المزارع" else "Farmer Full Name", progress.username),
                    Triple(Icons.Default.Phone, if (language == "AR") "رقم الهاتف والتواصل" else "Phone ID & Contact", progress.phone),
                    Triple(Icons.Default.LocationOn, if (language == "AR") "الولاية / المنطقة بالسودان" else "Sudan State / Region", progress.location),
                    Triple(Icons.Default.Agriculture, if (language == "AR") "نوع المحاصيل والتخصص" else "Primary Farm Focus & Crops", progress.farmSpecialization),
                    Triple(
                        Icons.Default.Landscape, 
                        if (language == "AR") "المساحة الكلية بالفدان" else "Total Cultivated Area", 
                        "${progress.farmSizeFeddans} " + (if (language == "AR") "فدان زراعي" else "Feddans")
                    )
                )

                infoItems.forEach { (icon, label, value) ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(GreenPrimary.copy(alpha = 0.08f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(imageVector = icon, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(16.dp))
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = label, fontSize = 9.sp, color = Color.Gray, fontWeight = FontWeight.SemiBold)
                            Text(text = value, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }

                Divider(color = Color.LightGray.copy(alpha = 0.3f))

                // High fidelity simulated secure barcode element
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(1.5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val barcodePattern = listOf(2, 4, 1, 3, 1, 4, 2, 1, 3, 2, 4, 1, 2, 1, 3, 2, 4, 1, 3)
                            barcodePattern.forEach { width ->
                                Box(
                                    modifier = Modifier
                                        .width(width.dp)
                                        .height(28.dp)
                                        .background(GreenPrimary.copy(alpha = 0.7f))
                                )
                            }
                        }
                        Text(
                            text = "SECURE-ID: HAW-${progress.userId.hashCode().let { if (it >= 0) it else -it } % 100000}",
                            fontSize = 8.sp,
                            color = Color.Gray,
                            fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Verified, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(12.dp))
                        Text(
                            text = if (language == "AR") "مُصادق وموثق" else "VERIFIED ID",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = GreenPrimary
                        )
                    }
                }
            }
        }

        // --- SECTION: SECURE MOBILE AUTHENTICATION STATUS ---
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = if (language == "AR") "🛡️ مصادقة وتوطين البيانات الآمنة" else "🛡️ Secure Data Localization & Hub",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = GreenPrimary
                )
                Text(
                    text = "Google Firebase Secure Node Hash ID:\nsiryon_60a7daf5_hawashamarket_node_central_sudan",
                    fontSize = 10.sp,
                    color = Color.Gray,
                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                )
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
                    Icon(imageVector = Icons.Default.MailOutline, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "siryon60@gmail.com", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                }
            }
        }

        // --- SECTION: PLATFORM PROMOTION AND BOOSTING PLANS ---
        if (progress.accountTier != "GOLD") {
            Card(
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.5.dp, Color(0xFFFFD700).copy(alpha = 0.5f)),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFDF2)),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(imageVector = Icons.Default.WorkspacePremium, contentDescription = null, tint = Color(0xFFC59B00))
                            Text(
                                text = if (language == "AR") "🚀 ترويج الإعلانات وترقية الحساب" else "🚀 Boost Ads & Upgrade Account",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF5E4900)
                            )
                        }
                        
                        Badge(containerColor = Color(0xFFFFD700).copy(alpha = 0.3f)) {
                            Text(
                                text = if (language == "AR") "موصى به" else "Recommended",
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF5E4900),
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Text(
                        text = if (language == "AR") 
                            "المزارع المميز يحصل على أولوية ظهور ٢ ضعف في السوق الفوري، مع شارات توثيق ذهبية لضمان ثقة المشترين في السودان."
                            else "Unlock up to 3x search visibility boosts in Sûq Markets, custom glowing borders, and verified VIP status badges to build confidence with dealers.",
                        fontSize = 11.sp,
                        color = Color.DarkGray,
                        lineHeight = 15.sp
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (progress.accountTier == "FREE") {
                            // Upgrade to SILVER
                            Button(
                                onClick = {
                                    viewModel.runIfRegisteredOrAuth {
                                        viewModel.initiateCheckoutForNewAd(
                                            title = if (language == "AR") "ترقية الحساب للباقة الفضية" else "Upgrade Account to Silver Tier",
                                            price = 4500.0,
                                            tier = "SILVER",
                                            adId = null
                                        )
                                    }
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(38.dp)
                                    .testTag("upgrade_silver_button"),
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7F8C8D))
                            ) {
                                Text(
                                    text = if (language == "AR") "الفضية (٤,٥٠٠ ج)" else "Silver (4,500 SDG)",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }

                        // Upgrade to GOLD
                        Button(
                            onClick = {
                                viewModel.runIfRegisteredOrAuth {
                                    viewModel.initiateCheckoutForNewAd(
                                        title = if (language == "AR") "ترقية الحساب للباقة الذهبية VIP" else "Upgrade Account to Golden VIP Tier",
                                        price = 8500.0,
                                        tier = "GOLD",
                                        adId = null
                                    )
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp)
                                .testTag("upgrade_gold_button"),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD4AF37))
                        ) {
                            Text(
                                    text = if (language == "AR") "الذهبية (٨,٥٠٠ ج)" else "Gold VIP (8,500 SDG)",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        } else {
            // Already VIP
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFDEB)),
                border = BorderStroke(1.dp, Color(0xFFFFD700)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Default.WorkspacePremium, contentDescription = null, tint = Color(0xFFFFD700), modifier = Modifier.size(32.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (language == "AR") "تهانينا! أنت عضو في الباقة الذهبية 🌟" else "Congratulations! Gold VIP Tier Active 🌟",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = Color(0xFF5E4900)
                        )
                        Text(
                            text = if (language == "AR") 
                                "جميع إعلاناتك المعروضة تتمتع بأولوية تصدر قصوى ومميزة بلمعان برونزي موثوق."
                                else "Your postings boast maximum search frequency index and custom active gold ribbons.",
                            fontSize = 10.sp,
                            color = Color.DarkGray
                        )
                    }
                }
            }
        }

        // --- SUBMISSIONS ACCORDION 1: MY LISTINGS / ADVERTISEMENTS ---
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(14.dp))
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { isAdsExpanded = !isAdsExpanded }
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(imageVector = Icons.Default.Agriculture, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                        Text(
                            text = if (language == "AR") "🌾 منتجاتي المعروضة للبيع" else "🌾 My Posted Agricultural Products",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = GreenPrimary
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Badge(containerColor = GreenPrimary.copy(alpha = 0.15f)) {
                            Text(
                                text = "${myListings.size}",
                                color = GreenPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                            )
                        }
                        Icon(
                            imageVector = if (isAdsExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                            contentDescription = "Expand",
                            tint = Color.Gray,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                if (isAdsExpanded) {
                    Column(modifier = Modifier.padding(start = 14.dp, end = 14.dp, bottom = 14.dp)) {
                        if (myListings.isEmpty()) {
                            Text(
                                text = if (language == "AR") "لم تقم بنشر أي منتجات أو إعلانات للبيع بعد." else "You haven't posted any products for sale yet.",
                                fontSize = 11.sp,
                                color = Color.Gray,
                                modifier = Modifier.padding(vertical = 10.dp)
                            )
                        } else {
                            myListings.forEach { listing ->
                                Card(
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(0.5.dp, Color.LightGray.copy(alpha = 0.5f)),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f)),
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                                ) {
                                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(text = listing.title, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                                Text(text = "${listing.price.toLong()} SDG | ${listing.location}", fontSize = 10.sp, color = Color.Gray)
                                            }
                                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                                IconButton(
                                                    onClick = {
                                                        editingListing = listing
                                                        editListingTitle = listing.title
                                                        editListingDesc = listing.description
                                                        editListingPrice = listing.price.toString()
                                                        editListingCategory = listing.category
                                                        editListingLocation = listing.location
                                                    },
                                                    modifier = Modifier.size(32.dp).testTag("edit_listing_${listing.id}")
                                                ) {
                                                    Icon(imageVector = Icons.Default.Edit, contentDescription = "Edit Listing", tint = GreenPrimary, modifier = Modifier.size(16.dp))
                                                }
                                                IconButton(
                                                    onClick = { viewModel.deleteListAd(listing) },
                                                    modifier = Modifier.size(32.dp).testTag("delete_listing_${listing.id}")
                                                ) {
                                                    Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete Listing", tint = Color.Red, modifier = Modifier.size(16.dp))
                                                }
                                            }
                                        }
                                        if (listing.description.isNotEmpty()) {
                                            Text(text = listing.description, fontSize = 10.sp, color = Color.Gray, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // --- SUBMISSIONS ACCORDION 2: MY SERVICE REQUESTS ---
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(14.dp))
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { isServicesExpanded = !isServicesExpanded }
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(imageVector = Icons.Default.Settings, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                        Text(
                            text = if (language == "AR") "🛠️ طلبات الخدمات الزراعية النشطة" else "🛠️ My Service Requests",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = GreenPrimary
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Badge(containerColor = GreenPrimary.copy(alpha = 0.15f)) {
                            Text(
                                text = "${myServiceRequests.size}",
                                color = GreenPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                            )
                        }
                        Icon(
                            imageVector = if (isServicesExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                            contentDescription = "Expand",
                            tint = Color.Gray,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                if (isServicesExpanded) {
                    Column(modifier = Modifier.padding(start = 14.dp, end = 14.dp, bottom = 14.dp)) {
                        if (myServiceRequests.isEmpty()) {
                            Text(
                                text = if (language == "AR") "لا توجد طلبات خدمات زراعية مضافة بواسطتك." else "You haven't requested any agricultural services yet.",
                                fontSize = 11.sp,
                                color = Color.Gray,
                                modifier = Modifier.padding(vertical = 10.dp)
                            )
                        } else {
                            myServiceRequests.forEach { req ->
                                Card(
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(0.5.dp, Color.LightGray.copy(alpha = 0.5f)),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f)),
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(10.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            val readableType = when (req.serviceType) {
                                                "machinery_rental" -> if (language == "AR") "تأجير آليات" else "Machinery Rental"
                                                "land_preparation" -> if (language == "AR") "حراثة وتحضير الأرض" else "Land Preparation"
                                                "crop_harvesting" -> if (language == "AR") "حصاد محاصيل" else "Crop Harvesting"
                                                "irrigation_setup" -> if (language == "AR") "تركيب ري" else "Irrigation Setup"
                                                "pest_control" -> if (language == "AR") "مكافحة آفات" else "Pest Control"
                                                else -> req.serviceTypeCustom.ifEmpty { req.serviceType }
                                            }
                                            Text(text = readableType, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                            Text(text = "${req.budget.toLong()} SDG | ${req.location}", fontSize = 10.sp, color = Color.Gray)
                                            if (req.details.isNotEmpty()) {
                                                Text(text = req.details, fontSize = 10.sp, color = Color.Gray, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                            }
                                        }
                                        IconButton(
                                            onClick = { viewModel.deleteServiceRequest(req) },
                                            modifier = Modifier.size(32.dp).testTag("delete_request_${req.id}")
                                        ) {
                                            Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete Service Request", tint = Color.Red, modifier = Modifier.size(16.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // --- SUBMISSIONS ACCORDION 3: MY APPLIED JOBS ---
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(14.dp))
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { isJobsExpanded = !isJobsExpanded }
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(imageVector = Icons.Default.WorkOutline, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                        Text(
                            text = if (language == "AR") "📋 طلبيات وفرص العمل المرسلة" else "📋 My Applied Job Postings",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = GreenPrimary
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Badge(containerColor = GreenPrimary.copy(alpha = 0.15f)) {
                            Text(
                                text = "${appliedJobs.size}",
                                color = GreenPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                            )
                        }
                        Icon(
                            imageVector = if (isJobsExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                            contentDescription = "Expand",
                            tint = Color.Gray,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                if (isJobsExpanded) {
                    Column(modifier = Modifier.padding(start = 14.dp, end = 14.dp, bottom = 14.dp)) {
                        if (appliedJobs.isEmpty()) {
                            Text(
                                text = if (language == "AR") "لم تتقدم لأي فرصة عمل بعد." else "No job applications filed yet.",
                                fontSize = 11.sp,
                                color = Color.Gray,
                                modifier = Modifier.padding(vertical = 10.dp)
                            )
                        } else {
                            appliedJobs.forEach { job ->
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = job.title, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        Text(text = job.description, fontSize = 10.sp, color = Color.Gray, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    }
                                    Badge(containerColor = Color.Blue.copy(alpha = 0.1f)) {
                                        Text(
                                            text = if (language == "AR") "مُرسل" else "Applied",
                                            color = Color.Blue,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // --- SUBMISSIONS ACCORDION 4: REGISTERED EVENTS ---
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(14.dp))
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { isEventsExpanded = !isEventsExpanded }
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(imageVector = Icons.Default.Event, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                        Text(
                            text = if (language == "AR") "📅 الورش والفعاليات المسجلة" else "📅 My Registered Agritech Events",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = GreenPrimary
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Badge(containerColor = GreenPrimary.copy(alpha = 0.15f)) {
                            Text(
                                text = "${registeredEvents.size}",
                                color = GreenPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                            )
                        }
                        Icon(
                            imageVector = if (isEventsExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                            contentDescription = "Expand",
                            tint = Color.Gray,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                if (isEventsExpanded) {
                    Column(modifier = Modifier.padding(start = 14.dp, end = 14.dp, bottom = 14.dp)) {
                        if (registeredEvents.isEmpty()) {
                            Text(
                                text = if (language == "AR") "لم تسجل في أي فعاليات زراعية بعد." else "No registered event seats reserved yet.",
                                fontSize = 11.sp,
                                color = Color.Gray,
                                modifier = Modifier.padding(vertical = 10.dp)
                            )
                        } else {
                            registeredEvents.forEach { event ->
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = event.title, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        Text(text = event.dateLocation, fontSize = 10.sp, color = Color.Gray)
                                    }
                                    Badge(containerColor = GreenPrimary.copy(alpha = 0.1f)) {
                                        Text(
                                            text = if (language == "AR") "مسجل" else "Going",
                                            color = GreenPrimary,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // --- SECTION: HAWASHA KNOWLEDGE PORTAL & OFFERS ---
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xF2F4F7FF)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = if (language == "AR") "ℹ️ مركز التوعية ودعم منصة حواشة" else "ℹ️ Support & Knowledge Hub",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E3A8A)
                )

                // Sub action 1: About Hawasha Vision
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { showAppInfoDialog = true }
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(imageVector = Icons.Default.Info, contentDescription = null, tint = Color(0xFF1E3A8A))
                        Text(
                            text = if (language == "AR") "رؤية منصة حواشة السودانية" else "Vision and Goals of Hawasha",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Icon(imageVector = Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                }

                // Sub action 2: Privacy policy
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { showPrivacyDialog = true }
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(imageVector = Icons.Default.Security, contentDescription = null, tint = Color(0xFF1E3A8A))
                        Text(
                            text = if (language == "AR") "قواعد الخصوصية وحماية البيانات" else "Privacy and Data Protection rules",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Icon(imageVector = Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                }

                // Sub action 3: WhatsApp direct chat shortcut
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .clickable {
                            Toast.makeText(
                                context,
                                if (language == "AR") "📞 جاري تشغيل المساعدة الفورية لواتساب حواشة..." else "📞 Initiating Hawasha direct WhatsApp helpline support...",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(imageVector = Icons.Default.Forum, contentDescription = null, tint = Color(0xFF1E3A8A))
                        Text(
                            text = if (language == "AR") "اتصل بالدعم الفني والمساعدة (واتساب)" else "Contact Hotline & Customer Care (WhatsApp)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Icon(imageVector = Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                }
            }
        }

        // 👑 APPLICATION OWNER PORTAL ENTRY
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFDEB)),
            modifier = Modifier
                .fillMaxWidth()
                .clickable { viewModel.navigateTo("owner_admin_portal") }
                .border(1.5.dp, Color(0xFFFFD700).copy(alpha = 0.6f), RoundedCornerShape(12.dp))
                .testTag("owner_portal_card")
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Admin Portal",
                            tint = Color(0xFFC59B00),
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = if (language == "AR") "لوحة مالك التطبيق" else "Application Owner Portal",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color(0xFF5E4900)
                        )
                    }
                    Badge(containerColor = Color(0xFFFFD700).copy(alpha = 0.2f)) {
                        Text(
                            text = if (language == "AR") "أدمن" else "Owner",
                            color = Color(0xFF5E4900),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
                Text(
                    text = if (language == "AR") 
                        "بوابة المالك المعتمدة لإدارة ومراجعة المدخلات: الموافقة على طلبات خبراء الاستشارة الجدد، تصفية وقبول إعلانات المعروضات الزراعية، الموافقة على الوظائف الشاغرة والفعاليات السودانية المضافة."
                        else "Secure administrative dashboard to approve new agricultural listings, verify consulting expert profiles, and manage community jobs and events.",
                    fontSize = 11.sp,
                    color = Color.DarkGray,
                    lineHeight = 16.sp
                )
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (language == "AR") "دخول لوحة التحكم ←" else "Enter Admin Dashboard →",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFB38900)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Logout Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { viewModel.logout() }
                .padding(vertical = 12.dp)
                .testTag("logout_button_profile"),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.Logout, contentDescription = "logout", tint = Color.Red.copy(alpha = 0.7f))
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = Tr.get("logout_btn", language), fontSize = 13.sp, color = Color.Red.copy(alpha = 0.8f), fontWeight = FontWeight.SemiBold)
            }
            Icon(imageVector = Icons.Default.KeyboardArrowRight, contentDescription = "chevron", tint = Color.Gray.copy(alpha = 0.5f), modifier = Modifier.size(16.dp))
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Deletion Request Account & Data Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showDeleteAccountDialog = true }
                .padding(vertical = 12.dp)
                .testTag("delete_account_request_row"),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = "delete space", tint = Color.Red.copy(alpha = 0.82f))
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = if (language == "AR") "طلب حذف الحساب والبيانات" else "Request Account & Data Deletion",
                    fontSize = 13.sp,
                    color = Color.Red.copy(alpha = 0.82f),
                    fontWeight = FontWeight.Bold
                )
            }
            Icon(imageVector = Icons.Default.KeyboardArrowRight, contentDescription = "chevron", tint = Color.Red.copy(alpha = 0.5f), modifier = Modifier.size(16.dp))
        }

        // --- DIALOGS HANDLING ---

        if (showAppInfoDialog) {
            AlertDialog(
                onDismissRequest = { showAppInfoDialog = false },
                title = {
                    Text(
                        text = if (language == "AR") "🌾 رؤية منصة حواشة الزراعية" else "🌾 The Hawasha Agritech Vision",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                text = {
                    Text(
                        text = if (language == "AR") 
                            "نهدف في منصة حواشة إلى رقمنة سلاسل الإمداد الزراعي وتدشين أكبر مجتمع تفاعلي يربط المزارعين السودانيين بالمرشدين والخبراء، للمساهمة في تحقيق معايير الأمن الغذائي وإدارة الإنتاج بأعلى كفاءة ممكنة."
                            else "Hawasha aims to digitize the agricultural supply chain in Sudan. By bridging hard-working farmers with top agronomy experts, we facilitate high-yield cropping, fair trade values, and regional food stability.",
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    )
                },
                confirmButton = {
                    TextButton(onClick = { showAppInfoDialog = false }) {
                        Text(text = if (language == "AR") "حسناً" else "Close", color = GreenPrimary)
                    }
                },
                shape = RoundedCornerShape(16.dp),
                containerColor = MaterialTheme.colorScheme.surface
            )
        }

        if (showPrivacyDialog) {
            AlertDialog(
                onDismissRequest = { showPrivacyDialog = false },
                title = {
                    Text(
                        text = if (language == "AR") "🛡️ سياسة الأمن وحفظ الخصوصية" else "🛡️ Secure Data safeguards",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                text = {
                    Text(
                        text = if (language == "AR") 
                            "كافة الحسابات، وقوائم الأسعار، وسجلات المحادثات مسجلة ومحفوظة بموجب معايير الأمان المحلية المشفرة. لا يمكن لأي أطراف خارجية استخدام أو الوصول لملفك الشخصي دون إذن صريح منك."
                            else "In compliance with digital protection standards, your state-identity credentials, market inventories, and consult logs reside in secure sandboxed caches. No third-party data tracking or surveillance occurs.",
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    )
                },
                confirmButton = {
                    TextButton(onClick = { showPrivacyDialog = false }) {
                        Text(text = if (language == "AR") "فهمت" else "I Understand", color = GreenPrimary)
                    }
                },
                shape = RoundedCornerShape(16.dp),
                containerColor = MaterialTheme.colorScheme.surface
            )
        }

        if (showDeleteAccountDialog) {
            val uriHandler = androidx.compose.ui.platform.LocalUriHandler.current
            AlertDialog(
                onDismissRequest = { showDeleteAccountDialog = false },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Delete, contentDescription = null, tint = Color.Red, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = if (language == "AR") "حذف الحساب والبيانات" else "Delete Account & Data",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Red
                        )
                    }
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = if (language == "AR")
                                "بموجب بنود وسياسات قوقل وقوانين حماية خصوصية البيانات الرقمية، يمكنك في أي وقت طلب حذف حسابك وكل بياناتك المسجلة على منصة حواشة بشكل نهائي (بما في ذلك معروضات المتجر، والوظائف، وسجل الدردشة، وبيانات الهوية الرقمية للبطاقة)."
                                else "In compliance with digital privacy laws and Google Developer policies, you have the right to request the permanent deletion of your Hawasha account and all associated records (including market ads, active job applications, direct chat logs, and profile identity information).",
                            fontSize = 11.sp,
                            lineHeight = 16.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        
                        Text(
                            text = if (language == "AR")
                                "يمكنك طلب تقديم الإزالة عبر بوابة الويب المخصصة لطلبات الحذف:"
                                else "You can request comprehensive data clearance online via our dedicated deletion URL:",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        // Visual Clickable Link Box
                        Card(
                            colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.08f)),
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, GreenPrimary.copy(alpha = 0.2f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    try {
                                        uriHandler.openUri("https://siryon60.github.io/hawashamarket-agnvqp/delete-account")
                                    } catch (e: Exception) {
                                        // fallback
                                    }
                                }
                                .testTag("delete_account_link_box")
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (language == "AR") "رابط بوابة حذف البيانات الرسمية" else "Official Account Deletion Link",
                                        fontSize = 9.sp,
                                        color = Color.Gray,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "https://siryon60.github.io/hawashamarket-agnvqp/delete-account",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = GreenPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Default.Language,
                                    contentDescription = "Open Web Link",
                                    tint = GreenPrimary,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }

                        Text(
                            text = if (language == "AR")
                                "تنبيه: سيؤدي الضغط على الزر الأحمر بالأسفل إلى تصفير بيانات ملفك الحالي محلياً لتسجيل الخروج فوراً."
                                else "Alternatively, clicking 'Confirm Deletion' below will instantly wipe your active profile and reset the local workspace database.",
                            fontSize = 10.sp,
                            color = Color.Gray,
                            lineHeight = 14.sp
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            showDeleteAccountDialog = false
                            viewModel.deleteUserAccountAndData()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.testTag("confirm_delete_account_button")
                    ) {
                        Text(text = if (language == "AR") "مسح وتصفير محلياً" else "Confirm Deletion", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDeleteAccountDialog = false }) {
                        Text(text = if (language == "AR") "إلغاء" else "Cancel", color = Color.Gray)
                    }
                },
                shape = RoundedCornerShape(16.dp),
                containerColor = MaterialTheme.colorScheme.surface
            )
        }

        if (editingListing != null) {
            AlertDialog(
                onDismissRequest = { editingListing = null },
                title = {
                    Text(
                        text = if (language == "AR") "تعديل بيانات المعروض" else "Edit Ad / Product Listing",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                text = {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = editListingTitle,
                            onValueChange = { editListingTitle = it },
                            label = { Text(if (language == "AR") "العنوان" else "Ad Title") },
                            modifier = Modifier.fillMaxWidth().testTag("edit_ad_title_input"),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GreenPrimary,
                                unfocusedBorderColor = Color.LightGray
                            )
                        )

                        OutlinedTextField(
                            value = editListingPrice,
                            onValueChange = { editListingPrice = it.filter { char -> char.isDigit() || char == '.' } },
                            label = { Text(if (language == "AR") "السعر (جنيه سوداني)" else "Price (SDG)") },
                            modifier = Modifier.fillMaxWidth().testTag("edit_ad_price_input"),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GreenPrimary,
                                unfocusedBorderColor = Color.LightGray
                            )
                        )

                        OutlinedTextField(
                            value = editListingLocation,
                            onValueChange = { editListingLocation = it },
                            label = { Text(if (language == "AR") "الولاية / الموقع" else "Location (State)") },
                            modifier = Modifier.fillMaxWidth().testTag("edit_ad_location_input"),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GreenPrimary,
                                unfocusedBorderColor = Color.LightGray
                            )
                        )

                        OutlinedTextField(
                            value = editListingDesc,
                            onValueChange = { editListingDesc = it },
                            label = { Text(if (language == "AR") "الوصف التفصيلي" else "Detailed Description") },
                            modifier = Modifier.fillMaxWidth().testTag("edit_ad_desc_input"),
                            shape = RoundedCornerShape(10.dp),
                            maxLines = 4,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GreenPrimary,
                                unfocusedBorderColor = Color.LightGray
                            )
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            val listing = editingListing
                            if (listing != null) {
                                viewModel.updateListingDetails(
                                    id = listing.id,
                                    title = editListingTitle.trim(),
                                    description = editListingDesc.trim(),
                                    price = editListingPrice.toDoubleOrNull() ?: listing.price,
                                    category = editListingCategory,
                                    location = editListingLocation.trim()
                                )
                            }
                            editingListing = null
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.testTag("save_listing_edit_button")
                    ) {
                        Text(text = if (language == "AR") "حفظ التغييرات" else "Save Changes", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { editingListing = null }, modifier = Modifier.testTag("cancel_listing_edit_button")) {
                        Text(text = if (language == "AR") "إلغاء" else "Cancel", color = Color.Gray, fontSize = 12.sp)
                    }
                },
                shape = RoundedCornerShape(16.dp),
                containerColor = MaterialTheme.colorScheme.surface
            )
        }

        if (showEditProfileDialog) {
            AlertDialog(
                onDismissRequest = { showEditProfileDialog = false },
                title = {
                    Text(
                        text = if (language == "AR") "تعديل الملف الشخصي للمزارع" else "Edit Farmer Profile Details",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                text = {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Full Name OutlinedTextField
                        OutlinedTextField(
                            value = editUsername,
                            onValueChange = { editUsername = it },
                            label = { Text(if (language == "AR") "الاسم الكامل" else "Full Name") },
                            modifier = Modifier.fillMaxWidth().testTag("edit_username_input"),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GreenPrimary,
                                unfocusedBorderColor = Color.LightGray
                            )
                        )

                        // Phone Number OutlinedTextField
                        OutlinedTextField(
                            value = editPhone,
                            onValueChange = { editPhone = it },
                            label = { Text(if (language == "AR") "رقم الهاتف / الاتصال" else "Phone / Messenger Contact") },
                            modifier = Modifier.fillMaxWidth().testTag("edit_phone_input"),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GreenPrimary,
                                unfocusedBorderColor = Color.LightGray
                            )
                        )

                        // Location OutlinedTextField
                        OutlinedTextField(
                            value = editLocation,
                            onValueChange = { editLocation = it },
                            label = { Text(if (language == "AR") "الولاية / المنطقة بالسودان" else "Sudanese State / Region") },
                            placeholder = { Text("e.g. Gezira, Sudan") },
                            modifier = Modifier.fillMaxWidth().testTag("edit_location_input"),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GreenPrimary,
                                unfocusedBorderColor = Color.LightGray
                            )
                        )

                        // Crop Specialization OutlinedTextField
                        OutlinedTextField(
                            value = editSpecialization,
                            onValueChange = { editSpecialization = it },
                            label = { Text(if (language == "AR") "التخصص / المحاصيل الرئيسية" else "Primary Crops Focused") },
                            placeholder = { Text("e.g. Sorghum, Arabic Gum") },
                            modifier = Modifier.fillMaxWidth().testTag("edit_specialization_input"),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GreenPrimary,
                                unfocusedBorderColor = Color.LightGray
                            )
                        )

                        // Farm Size OutlinedTextField
                        OutlinedTextField(
                            value = editSizeFeddans,
                            onValueChange = { editSizeFeddans = it.filter { char -> char.isDigit() } },
                            label = { Text(if (language == "AR") "المساحة الكلية (بالفدان)" else "Total Farm Size (Feddans)") },
                            modifier = Modifier.fillMaxWidth().testTag("edit_farm_size_input"),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GreenPrimary,
                                unfocusedBorderColor = Color.LightGray
                            )
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            val sizeAsInt = editSizeFeddans.toIntOrNull() ?: progress.farmSizeFeddans
                            viewModel.updateUserProfile(
                                username = editUsername.trim(),
                                phone = editPhone.trim(),
                                location = editLocation.trim(),
                                farmSpecialization = editSpecialization.trim(),
                                farmSizeFeddans = sizeAsInt
                            )
                            showEditProfileDialog = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.testTag("save_profile_button")
                    ) {
                        Text(text = if (language == "AR") "حفظ التغييرات" else "Save Details", color = Color.White)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showEditProfileDialog = false }) {
                        Text(text = if (language == "AR") "إلغاء" else "Cancel", color = Color.Gray)
                    }
                },
                shape = RoundedCornerShape(16.dp),
                containerColor = MaterialTheme.colorScheme.surface
            )
        }
    }
}

@Composable
fun AuthScreen(viewModel: HawashaViewModel, language: String) {
    val phone by viewModel.authPhoneInput.collectAsStateWithLifecycle()
    val password by viewModel.authPasswordInput.collectAsStateWithLifecycle()
    val username by viewModel.authUsernameInput.collectAsStateWithLifecycle()
    val location by viewModel.authLocationInput.collectAsStateWithLifecycle()
    val otp by viewModel.authOtpInput.collectAsStateWithLifecycle()

    val error by viewModel.authError.collectAsStateWithLifecycle()
    val isLoading by viewModel.isAuthLoading.collectAsStateWithLifecycle()
    val sentCode by viewModel.activeOtpSentCode.collectAsStateWithLifecycle()

    var isRegisterMode by remember { mutableStateOf(false) }
    var isPasswordVisible by remember { mutableStateOf(false) }

    val context = LocalContext.current

    // Display a simulated Toast when the OTP code is generated to helper user
    LaunchedEffect(sentCode) {
        if (sentCode != null) {
            Toast.makeText(
                context,
                if (language == "AR") "🔑 رمز التحقق التجريبي هو: $sentCode" else "🔑 Simulated Verification Code: $sentCode",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        // Large Premium Branding Logo & Banner
        Box(
            modifier = Modifier
                .size(76.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(GreenPrimary),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Smartphone,
                contentDescription = "Hawasha Auth Logo",
                tint = Color.White,
                modifier = Modifier.size(40.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = Tr.get("auth_welcome", language),
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            color = GreenPrimary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = Tr.get("auth_banner_desc", language),
            fontSize = 11.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(28.dp))

        if (sentCode != null) {
            // STEP 2: ENTER OTP
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, GreenPrimary.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = Tr.get("auth_sms_code", language),
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = EarthBrown
                    )

                    Text(
                        text = if (language == "AR") 
                            "لقد أرسلنا رمز تفعيل تجريبي إلى الرقم $phone"
                            else "We have sent a test activation SMS to $phone",
                        fontSize = 11.sp,
                        color = Color.Gray,
                        textAlign = TextAlign.Center
                    )

                    // Simulated OTP Highlight Banner
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(GreenSecondary.copy(alpha = 0.12f), RoundedCornerShape(8.dp))
                            .padding(12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (language == "AR") "🔑 رمز التحقق التجريبي: $sentCode" else "🔑 Simulated OTP: $sentCode",
                            color = GreenPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }

                    OutlinedTextField(
                        value = otp,
                        onValueChange = { viewModel.authOtpInput.value = it },
                        label = { Text(Tr.get("auth_sms_code", language)) },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "OTP") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("auth_otp_field"),
                        singleLine = true
                    )

                    if (error.isNotEmpty()) {
                        Text(
                            text = error,
                            color = Color.Red,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }

                    Button(
                        onClick = { viewModel.confirmOtpAndRegister() },
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("auth_verify_button")
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp))
                        } else {
                            Text(Tr.get("auth_verify_sms", language), color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }

                    TextButton(
                        onClick = { viewModel.clearAuthForm() }
                    ) {
                        Text(
                            text = if (language == "AR") "تغيير رقم الهاتف" else "Change Phone Number",
                            color = GreenPrimary,
                            fontSize = 11.sp
                        )
                    }
                }
            }
        } else {
            // STEP 1: INTERACTIVE LOGIN OR REGISTRATION DETAILS
            // Tab Header Switcher
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.LightGray.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                    .padding(4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (!isRegisterMode) GreenPrimary else Color.Transparent)
                        .clickable { 
                            isRegisterMode = false
                            viewModel.authError.value = ""
                        }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = Tr.get("auth_login", language),
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = if (!isRegisterMode) Color.White else Color.Gray
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isRegisterMode) GreenPrimary else Color.Transparent)
                        .clickable { 
                            isRegisterMode = true
                            viewModel.authError.value = ""
                        }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = Tr.get("auth_register", language),
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = if (isRegisterMode) Color.White else Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                // PHONE NUMBER input
                OutlinedTextField(
                    value = phone,
                    onValueChange = { viewModel.authPhoneInput.value = it },
                    label = { Text(Tr.get("auth_phone", language)) },
                    placeholder = { Text("+249 9X XXX XXXX") },
                    leadingIcon = { 
                        Row(
                            verticalAlignment = Alignment.CenterVertically, 
                            modifier = Modifier.padding(start = 12.dp, end = 6.dp)
                        ) {
                            Text("🇸🇩", fontSize = 18.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.Default.Phone, contentDescription = "Phone")
                        } 
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("auth_phone_field"),
                    singleLine = true
                )

                // FULL NAME input (Register mode only)
                if (isRegisterMode) {
                    OutlinedTextField(
                        value = username,
                        onValueChange = { viewModel.authUsernameInput.value = it },
                        label = { Text(Tr.get("auth_username", language)) },
                        placeholder = { Text(if (language == "AR") "أحمد محمد" else "Mohamed Ahmed") },
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = "User") },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("auth_username_field"),
                        singleLine = true
                    )

                    // LOCATION SELECTOR (Pre-set states)
                    val locations = listOf(
                        "Khartoum | الخرطوم",
                        "Al Jazirah | الجزيرة",
                        "Al Qadarif | القضارف",
                        "River Nile | نهر النيل",
                        "Sennar | سنار",
                        "White Nile | النيل الأبيض",
                        "Kassala | كسلا",
                        "North Kordofan | شمال كردفان"
                    )
                    var expandedDropdown by remember { mutableStateOf(false) }

                    Box(modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = location,
                            onValueChange = { },
                            readOnly = true,
                            label = { Text(Tr.get("auth_location", language)) },
                            leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = "Location") },
                            trailingIcon = { 
                                IconButton(onClick = { expandedDropdown = !expandedDropdown }) {
                                    Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "expand")
                                }
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { expandedDropdown = !expandedDropdown }
                                .testTag("auth_location_field")
                        )
                        DropdownMenu(
                            expanded = expandedDropdown,
                            onDismissRequest = { expandedDropdown = false },
                            modifier = Modifier.fillMaxWidth(0.85f)
                        ) {
                            locations.forEach { loc ->
                                DropdownMenuItem(
                                    text = { Text(text = loc, fontSize = 12.sp) },
                                    onClick = {
                                        viewModel.authLocationInput.value = loc
                                        expandedDropdown = false
                                    }
                                )
                            }
                        }
                    }
                }

                // PASSWORD input
                OutlinedTextField(
                    value = password,
                    onValueChange = { viewModel.authPasswordInput.value = it },
                    label = { Text(Tr.get("auth_password", language)) },
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Lock") },
                    trailingIcon = {
                        val icon = if (isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                        IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                            Icon(imageVector = icon, contentDescription = "password visibility toggle")
                        }
                    },
                    visualTransformation = if (isPasswordVisible) androidx.compose.ui.text.input.VisualTransformation.None else androidx.compose.ui.text.input.PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("auth_password_field"),
                    singleLine = true
                )

                if (error.isNotEmpty()) {
                    Text(
                        text = error,
                        color = Color.Red,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // ACTION BUTTON
                Button(
                    onClick = {
                        if (isRegisterMode) {
                            viewModel.registerNewUser()
                        } else {
                            viewModel.loginWithPhone()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("auth_action_button")
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp))
                    } else {
                        val txt = if (isRegisterMode) Tr.get("auth_get_sms", language) else Tr.get("auth_login", language)
                        Text(text = txt, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }

                // GUEST / SKIP BUTTON
                OutlinedButton(
                    onClick = { viewModel.continueAsGuest() },
                    border = BorderStroke(1.dp, GreenPrimary.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("auth_guest_button")
                ) {
                    Text(
                        text = Tr.get("auth_guest", language),
                        color = GreenPrimary,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Switch option text helper
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isRegisterMode) Tr.get("auth_has_account", language) else Tr.get("auth_no_account", language),
                        fontSize = 11.sp,
                        color = Color.Gray,
                        modifier = Modifier.clickable {
                            isRegisterMode = !isRegisterMode
                            viewModel.authError.value = ""
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
fun AgroWeatherComponent(viewModel: HawashaViewModel, language: String) {
    val isArabic = language == "AR"
    val selectedRegionId by viewModel.selectedWeatherRegion.collectAsStateWithLifecycle()
    val weatherDataState by viewModel.weatherState.collectAsStateWithLifecycle()
    val aiAdvisory by viewModel.aiWeatherAdvisory.collectAsStateWithLifecycle()
    val isLoadingWeatherAi by viewModel.isLoadingWeatherAi.collectAsStateWithLifecycle()

    val weather = weatherDataState ?: return

    val regionsList = listOf(
        Pair("gezira", if (isArabic) "الجزيرة" else "Gezira"),
        Pair("qadarif", if (isArabic) "القضارف" else "Qadarif"),
        Pair("khartoum", if (isArabic) "الخرطوم" else "Khartoum"),
        Pair("river_nile", if (isArabic) "نهر النيل" else "River Nile"),
        Pair("sennar", if (isArabic) "سنار" else "Sennar"),
        Pair("kassala", if (isArabic) "كسلا" else "Kassala"),
        Pair("kordofan", if (isArabic) "كردفان" else "Kordofan")
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.3f)), RoundedCornerShape(16.dp))
            .padding(14.dp)
    ) {
        // --- TITLE AND PULSING STATUS ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = if (isArabic) "مراقب الطقس الزراعي" else "Agro-Weather Monitor",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (isArabic) "الولاية: ${weather.nameAr}" else "Region: ${weather.nameEn}",
                    fontSize = 11.sp,
                    color = Color.Gray
                )
            }

            // PULSING LIVE INDICATOR & REFRESH TELEMETRY
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Pulse dot
                Box(contentAlignment = Alignment.Center) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF4CAF50).copy(alpha = 0.4f))
                    )
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF4CAF50))
                    )
                }
                Text(
                    text = if (isArabic) "بث مباشر" else "LIVE",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4CAF50)
                )

                // Refresh button
                IconButton(
                    onClick = { viewModel.refreshWeatherTelemetry() },
                    modifier = Modifier
                        .size(28.dp)
                        .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Simulate telemetry refresh",
                        tint = GreenPrimary,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // --- REGION INTERACTIVE CHIPS SCROLLER ---
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(regionsList) { (id, name) ->
                val isSelected = selectedRegionId == id
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isSelected) GreenPrimary else Color.LightGray.copy(alpha = 0.15f))
                        .border(
                            BorderStroke(
                                1.dp,
                                if (isSelected) GreenPrimary else Color.LightGray.copy(alpha = 0.3f)
                            ),
                            RoundedCornerShape(20.dp)
                        )
                        .clickable { viewModel.selectWeatherRegion(id) }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = name,
                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- TEMPERATURE AND KEY WEATHER HERO VIEW ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(GreenPrimary.copy(alpha = 0.05f))
                .border(BorderStroke(1.dp, GreenPrimary.copy(alpha = 0.15f)), RoundedCornerShape(12.dp))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.WbSunny,
                    contentDescription = "Weather Icon",
                    tint = Color(0xFFFFB300),
                    modifier = Modifier.size(36.dp)
                )
                Column {
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = "${weather.currentTemp}",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "°C",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = GreenPrimary,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                    Text(
                        text = if (isArabic) "المحاصيل: ${weather.cropTypeAr}" else "Crops: ${weather.cropTypeEn}",
                        fontSize = 10.sp,
                        color = Color.DarkGray
                    )
                }
            }

            // SUITABILITY INDEX BADGE
            Column(horizontalAlignment = Alignment.End) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(
                            when {
                                weather.soilMoisture in 50..75 && weather.windSpeed <= 14 -> Color(0xFFE8F5E9)
                                weather.soilMoisture < 40 -> Color(0xFFFFF3E0)
                                else -> Color(0xFFECEFF1)
                            }
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (isArabic) {
                            when {
                                weather.soilMoisture in 50..75 && weather.windSpeed <= 14 -> "رعاية ممتازة"
                                weather.soilMoisture < 40 -> "جفاف - ري ضروري"
                                else -> "طقس معتدل"
                            }
                        } else {
                            when {
                                weather.soilMoisture in 50..75 && weather.windSpeed <= 14 -> "Optimal Farming"
                                weather.soilMoisture < 40 -> "Dry - Watering Req."
                                else -> "Moderate Status"
                            }
                        },
                        color = when {
                            weather.soilMoisture in 50..75 && weather.windSpeed <= 14 -> Color(0xFF2E7D32)
                            weather.soilMoisture < 40 -> Color(0xFFE65100)
                            else -> Color(0xFF37474F)
                        },
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isArabic) "صلاحية حواشات" else "Irrigate Status Indicator",
                    fontSize = 9.sp,
                    color = Color.Gray
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- 6-METRICS AGRICULTURAL SPECIFIC GRID ---
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // Soil Moisture
                MetricAgriCard(
                    title = if (isArabic) "رطوبة التربة" else "Soil Moisture",
                    value = "${weather.soilMoisture}%",
                    desc = if (isArabic) {
                        when (weather.soilMoisture) {
                            in 55..75 -> "رطبة كافية للإنبات"
                            in 40..54 -> "متوسطة"
                            else -> "جافة - حرك الحواشة"
                        }
                    } else {
                        when (weather.soilMoisture) {
                            in 55..75 -> "Optimal sprouting"
                            in 40..54 -> "Medium moisture"
                            else -> "Arid - irrigate soon"
                        }
                    },
                    icon = Icons.Default.WaterDrop,
                    iconColor = Color(0xFF2196F3),
                    modifier = Modifier.weight(1f)
                )

                // Wind Spray suitability
                val sprayingSafe = weather.windSpeed <= 14 && weather.rainChance < 40
                MetricAgriCard(
                    title = if (isArabic) "الرياح وبخ السموم" else "Wind & Spraying",
                    value = "${weather.windSpeed} km/h",
                    desc = if (isArabic) {
                        if (sprayingSafe) "آمن لبخ المبيدات" else "خطر: لا تبخ نهاراً"
                    } else {
                        if (sprayingSafe) "Safe for spraying" else "Danger: Drift risk"
                    },
                    icon = Icons.Default.Air,
                    iconColor = if (sprayingSafe) Color(0xFF4CAF50) else Color(0xFFF44336),
                    modifier = Modifier.weight(1f)
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // Potential ET Rate
                MetricAgriCard(
                    title = if (isArabic) "النتح المائي اليومي" else "Evapotranspiration",
                    value = "${weather.evapotranspiration} mm/d",
                    desc = if (isArabic) "تسرب مياه الأرض نهاراً" else "Water vap rate per day",
                    icon = Icons.Default.Thermostat,
                    iconColor = Color(0xFFFF5722),
                    modifier = Modifier.weight(1f)
                )

                // Solar Intensity
                MetricAgriCard(
                    title = if (isArabic) "شدة وهج الشمس" else "Solar Radiation",
                    value = "${weather.solarRadiation} W/m²",
                    desc = if (isArabic) {
                        if (weather.solarRadiation >= 800) "وهج مكثف نهاراً" else "حالة معتدلة"
                    } else {
                        if (weather.solarRadiation >= 800) "Intense high UV" else "Mild cloud shade"
                    },
                    icon = Icons.Default.WbSunny,
                    iconColor = Color(0xFFFF9800),
                    modifier = Modifier.weight(1f)
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // Relative Humidity
                MetricAgriCard(
                    title = if (isArabic) "الرطوبة النسبية" else "Air Humidity",
                    value = "${weather.humidity}%",
                    desc = if (isArabic) "رطوبة الهواء الجوي" else "Ambient humidity",
                    icon = Icons.Default.WaterDrop,
                    iconColor = Color(0xFF00BCD4),
                    modifier = Modifier.weight(1f)
                )

                // Precipitation Chance
                MetricAgriCard(
                    title = if (isArabic) "احتمال هطول المطر" else "Precipitation",
                    value = "${weather.rainChance}%",
                    desc = if (isArabic) {
                        if (weather.rainChance >= 40) "زخات مطرية مغذية" else "احتمال ضعيف"
                    } else {
                        if (weather.rainChance >= 40) "Beneficial rain expected" else "Negligible risk"
                    },
                    icon = Icons.Default.Agriculture,
                    iconColor = Color(0xFF9C27B0),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- 3-DAY PLANNING FORECASTS ROW ---
        Text(
            text = if (isArabic) "توقعات الأبواب والري للمزارع" else "Agricultural 3-Day Planning",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(bottom = 6.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            weather.forecast3Day.forEach { day ->
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .border(
                            BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.25f)),
                            RoundedCornerShape(8.dp)
                        ),
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                ) {
                    Column(
                        modifier = Modifier.padding(6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = if (isArabic) day.dayOfWeekAr else day.dayOfWeekEn,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Icon(
                            imageVector = when {
                                day.rainChance >= 50 -> Icons.Default.WaterDrop
                                day.tempHigh >= 40 -> Icons.Default.WbSunny
                                else -> Icons.Default.Air
                            },
                            contentDescription = "Forecast Icon",
                            tint = when {
                                day.rainChance >= 50 -> Color(0xFF2196F3)
                                day.tempHigh >= 40 -> Color(0xFFFF9800)
                                else -> Color(0xFF90A4AE)
                            },
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "${day.tempHigh}° / ${day.tempLow}°",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.DarkGray
                        )
                        Text(
                            text = if (isArabic) day.conditionAr else day.conditionEn,
                            fontSize = 8.sp,
                            color = Color.Gray,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            maxLines = 1
                        )
                        // Sui indicator in tiny text
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    if (day.rainChance >= 50) Color(0xFFE3F2FD) else Color(0xFFE8F5E9)
                                )
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (isArabic) {
                                    if (day.rainChance >= 50) "ري سماوي" else "ملائم لبخ"
                                } else {
                                    if (day.rainChance >= 50) "Free Rain" else "Active Sowing"
                                },
                                fontSize = 7.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (day.rainChance >= 50) Color(0xFF0D47A1) else Color(0xFF1B5E20)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- AI METEOROLOGY & ADVISORY PANEL ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFFFF9C4).copy(alpha = 0.25f))
                .border(BorderStroke(1.dp, Color(0xFFFBC02D).copy(alpha = 0.3f)), RoundedCornerShape(12.dp))
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = "AI spark",
                        tint = Color(0xFFF57F17),
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (isArabic) "المرشد الأرصادي الذكي" else "AI Agro-Advisory Guide",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF5D4037)
                    )
                }

                // AI Model Badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(Color(0xFFFFF59D))
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "Gemini AI",
                        fontSize = 7.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFF57F17)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            if (aiAdvisory.isNotEmpty()) {
                // Generated advice render
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = aiAdvisory,
                        fontSize = 11.sp,
                        color = Color(0xFF4E342E),
                        lineHeight = 16.sp
                    )
                    
                    Spacer(
                        modifier = Modifier
                            .height(1.dp)
                            .fillMaxWidth()
                            .background(Color(0xFFFBC02D).copy(alpha = 0.2f))
                    )

                    // Re-generate button
                    TextButton(
                        onClick = { viewModel.generateAiWeatherAdvisory() },
                        modifier = Modifier.align(Alignment.End),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Regenerate",
                            tint = Color(0xFFF57F17),
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (isArabic) "إعادة توليد التقرير" else "Re-generate Report",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFF57F17)
                        )
                    }
                }
            } else {
                // Call-To-Action to consult Gemini
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (isArabic) {
                            "أنتج توجيهات زراعية مشخصة للـ 24 ساعة القادمة بحسب تفاصيل هذا الطقس."
                        } else {
                            "Generate customized daily advice mapping your crops to the current live heat data."
                        },
                        fontSize = 10.sp,
                        color = Color.Gray,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    if (isLoadingWeatherAi) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CircularProgressIndicator(
                                color = Color(0xFFF57F17),
                                modifier = Modifier.size(16.dp),
                                strokeWidth = 2.dp
                            )
                            Text(
                                text = if (isArabic) {
                                    "تحليل القمر الصناعي لمشروع الأرصاد..."
                                } else {
                                    "Consulting satellite crop telemetry..."
                                },
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF5D4037)
                            )
                        }
                    } else {
                        Button(
                            onClick = { viewModel.generateAiWeatherAdvisory() },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF8F5E9)),
                            border = BorderStroke(1.dp, Color(0xFFFBC02D)),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(38.dp)
                                .testTag("generate_weather_ai_btn"),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoAwesome,
                                    contentDescription = "AI Sparkle",
                                    tint = Color(0xFFF57F17),
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = if (isArabic) "توليد نصائح الأرصاد الذكية" else "Generate Smart Weather Alert",
                                    color = Color(0xFF5D4037),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MetricAgriCard(
    title: String,
    value: String,
    desc: String,
    icon: ImageVector,
    iconColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .border(
                BorderStroke(0.5.dp, Color.LightGray.copy(alpha = 0.25f)),
                RoundedCornerShape(10.dp)
            ),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.15f))
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    fontSize = 10.sp,
                    color = Color.Gray,
                    fontWeight = FontWeight.Medium
                )
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(14.dp)
                )
            }
            Text(
                text = value,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = desc,
                fontSize = 8.sp,
                color = Color.DarkGray,
                maxLines = 1,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun OwnerAdminPortalScreen(viewModel: HawashaViewModel, language: String) {
    val experts by viewModel.experts.collectAsStateWithLifecycle()
    val listings by viewModel.listings.collectAsStateWithLifecycle()
    val customJobs by viewModel.customJobs.collectAsStateWithLifecycle()
    val customEvents by viewModel.customEvents.collectAsStateWithLifecycle()
    val proposals by viewModel.submittedProposals.collectAsStateWithLifecycle()

    var activeTab by remember { mutableStateOf(0) } // 0: Consultants, 1: Listings, 2: Jobs, 3: Events
    val context = LocalContext.current

    // Admin direct adding form states for new consultant
    var showDirectAddConsultant by remember { mutableStateOf(false) }
    var newContNameEn by remember { mutableStateOf("") }
    var newContNameAr by remember { mutableStateOf("") }
    var newContSpecEn by remember { mutableStateOf("") }
    var newContSpecAr by remember { mutableStateOf("") }
    var newContLocationEn by remember { mutableStateOf("Khartoum") }
    var newContLocationAr by remember { mutableStateOf("الخرطوم") }
    var newContExp by remember { mutableStateOf("8") }
    var newContBioEn by remember { mutableStateOf("") }
    var newContBioAr by remember { mutableStateOf("") }
    var newContAvatar by remember { mutableStateOf("dr_ahmed") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Top row header with Back action
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = { viewModel.navigateTo("account") },
                    modifier = Modifier.testTag("admin_back_btn")
                ) {
                    Icon(imageVector = Icons.AutoMirrored.Default.ArrowBack, contentDescription = "back")
                }
                Text(
                    text = if (language == "AR") "لوحة تحكم مالك التطبيق" else "Application Owner Portal",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // System Health Quick stats overview
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            val pendingEx = experts.filter { !it.isApproved }.size
            val pendingList = listings.filter { !it.isApproved }.size

            MetricAgriCard(
                title = if (language == "AR") "مستشارين معلقين" else "Pending Advisors",
                value = pendingEx.toString(),
                desc = if (language == "AR") "طلبات متبقية" else "Credentials left",
                icon = Icons.Default.Groups,
                iconColor = Color(0xFFC59B00),
                modifier = Modifier.weight(1f)
            )
            MetricAgriCard(
                title = if (language == "AR") "معروضات معلقة" else "Pending Ads",
                value = pendingList.toString(),
                desc = if (language == "AR") "إعلانات السوق الجديدة" else "New market ads",
                icon = Icons.Default.Store,
                iconColor = GreenPrimary,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Category Tab row with badges showing pending review items count
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            listOf(
                Pair(if (language == "AR") "المستشارين" else "Advisors", experts.filter { !it.isApproved }.size),
                Pair(if (language == "AR") "الإعلانات" else "Ads", listings.filter { !it.isApproved }.size),
                Pair(if (language == "AR") "الوظائف" else "Jobs", customJobs.filter { !it.isApproved }.size),
                Pair(if (language == "AR") "الفعاليات" else "Events", customEvents.filter { !it.isApproved }.size),
                Pair(if (language == "AR") "العروض" else "Proposals", proposals.size)
            ).forEachIndexed { index, pair ->
                val isSelected = activeTab == index
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isSelected) GreenPrimary else Color.LightGray.copy(alpha = 0.3f))
                        .clickable { activeTab = index }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = pair.first,
                            color = if (isSelected) Color.White else Color.Black,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 11.sp
                        )
                        if (pair.second > 0) {
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Color.Red)
                                    .size(16.dp)
                            ) {
                                Text(
                                    text = pair.second.toString(),
                                    color = Color.White,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.align(Alignment.Center)
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tab detail layout rendering
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (activeTab == 0) {
                // CONSULTANTS MANAGEMENT PANEL
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 6.dp)
                    ) {
                        Button(
                            onClick = { showDirectAddConsultant = !showDirectAddConsultant },
                            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("admin_toggle_add_consultant")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = if (showDirectAddConsultant) Icons.Default.Close else Icons.Default.Add,
                                    contentDescription = null
                                )
                                Text(
                                    text = if (language == "AR") "إضافة مستشار جديد فوراً (معتمد)" else "Directly Add Verified Consultant",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }

                if (showDirectAddConsultant) {
                    item {
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, GreenPrimary.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                                .padding(12.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = if (language == "AR") "إنشاء مستشار جديد مباشرة:" else "Directly Create New Expert Profile:",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = GreenPrimary
                                )

                                OutlinedTextField(
                                    value = newContNameEn,
                                    onValueChange = { newContNameEn = it },
                                    label = { Text("English Name", fontSize = 10.sp) },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth().testTag("add_c_name_en")
                                )
                                OutlinedTextField(
                                    value = newContNameAr,
                                    onValueChange = { newContNameAr = it },
                                    label = { Text("الاسم بالكامل (العربية)", fontSize = 10.sp) },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth().testTag("add_c_name_ar")
                                )
                                OutlinedTextField(
                                    value = newContSpecEn,
                                    onValueChange = { newContSpecEn = it },
                                    label = { Text("Specialty (English)", fontSize = 10.sp) },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth().testTag("add_c_spec_en")
                                )
                                OutlinedTextField(
                                    value = newContSpecAr,
                                    onValueChange = { newContSpecAr = it },
                                    label = { Text("التخصص (العربية)", fontSize = 10.sp) },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth().testTag("add_c_spec_ar")
                                )
                                OutlinedTextField(
                                    value = newContLocationEn,
                                    onValueChange = { newContLocationEn = it },
                                    label = { Text("Location (English)", fontSize = 10.sp) },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                OutlinedTextField(
                                    value = newContLocationAr,
                                    onValueChange = { newContLocationAr = it },
                                    label = { Text("الولاية (العربية)", fontSize = 10.sp) },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                OutlinedTextField(
                                    value = newContExp,
                                    onValueChange = { newContExp = it },
                                    label = { Text("Years of Experience | سنوات الخبرة", fontSize = 10.sp) },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    modifier = Modifier.fillMaxWidth()
                                )
                                OutlinedTextField(
                                    value = newContBioEn,
                                    onValueChange = { newContBioEn = it },
                                    label = { Text("English Biography", fontSize = 10.sp) },
                                    modifier = Modifier.fillMaxWidth()
                                )
                                OutlinedTextField(
                                    value = newContBioAr,
                                    onValueChange = { newContBioAr = it },
                                    label = { Text("النبذة التعريفية المعتمدة", fontSize = 10.sp) },
                                    modifier = Modifier.fillMaxWidth()
                                )

                                Button(
                                    onClick = {
                                        val expYears = newContExp.toIntOrNull() ?: 8
                                        if (newContNameEn.isNotBlank() && newContNameAr.isNotBlank() && newContSpecEn.isNotBlank() && newContSpecAr.isNotBlank()) {
                                            viewModel.submitConsultantApplication(
                                                nameEn = newContNameEn,
                                                nameAr = newContNameAr,
                                                specialtyEn = newContSpecEn,
                                                specialtyAr = newContSpecAr,
                                                bioEn = newContBioEn,
                                                bioAr = newContBioAr,
                                                locationEn = newContLocationEn,
                                                locationAr = newContLocationAr,
                                                experienceYears = expYears,
                                                avatar = newContAvatar,
                                                asApprovedByOwner = true
                                            )
                                            Toast.makeText(context, "Consultant added successfully and is instantly online!", Toast.LENGTH_SHORT).show()
                                            showDirectAddConsultant = false
                                            newContNameEn = ""
                                            newContNameAr = ""
                                            newContSpecEn = ""
                                            newContSpecAr = ""
                                            newContBioEn = ""
                                            newContBioAr = ""
                                        } else {
                                            Toast.makeText(context, "Please enter all required fields", Toast.LENGTH_SHORT).show()
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                    modifier = Modifier.fillMaxWidth().testTag("add_c_submit_btn")
                                ) {
                                    Text(text = if (language == "AR") "إضافة المطور في النظام" else "Add Live Advisor", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }

                // Listing Unapproved/Applicants Consultant candidates
                val pendingConsultants = experts.filter { !it.isApproved }
                if (pendingConsultants.isEmpty()) {
                    item {
                        Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                            Text(
                                text = if (language == "AR") "لا توجد طلبات مستشارين معلقة حالياً." else "No pending expert registrations awaiting review.",
                                color = Color.Gray,
                                fontSize = 11.sp
                            )
                        }
                    }
                } else {
                    items(pendingConsultants) { exp ->
                        Card(
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFF9FBE7))
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = if (language == "AR") exp.nameAr else exp.nameEn, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        Text(text = if (language == "AR") exp.specialtyAr else exp.specialtyEn, fontSize = 10.sp, color = GreenPrimary, fontWeight = FontWeight.SemiBold)
                                        Text(text = "${if (language == "AR") "الخبرة:" else "Exp:"} ${exp.experienceYears} ${if (language == "AR") "سنوات" else "yrs"}", fontSize = 10.sp, color = Color.Gray)
                                    }
                                    Box(
                                        modifier = Modifier
                                            .clip(CircleShape)
                                            .background(Color.LightGray.copy(alpha = 0.4f))
                                            .size(40.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Face,
                                            contentDescription = null,
                                            modifier = Modifier.align(Alignment.Center).size(22.dp)
                                        )
                                    }
                                }

                                Text(
                                    text = if (language == "AR") exp.bioAr else exp.bioEn,
                                    fontSize = 11.sp,
                                    color = Color.DarkGray
                                )

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Button(
                                        onClick = {
                                            viewModel.approveExpert(exp.id)
                                            Toast.makeText(context, "Approved expert profile", Toast.LENGTH_SHORT).show()
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                        modifier = Modifier.weight(1f).height(32.dp).testTag("approve_exp_${exp.id}")
                                    ) {
                                        Text(text = if (language == "AR") "موافقة وتوثيق" else "Approve & Verify", fontSize = 10.sp)
                                    }

                                    Button(
                                        onClick = {
                                            viewModel.deleteExpert(exp)
                                            Toast.makeText(context, "Consultant request rejected/deleted", Toast.LENGTH_SHORT).show()
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red.copy(alpha = 0.8f)),
                                        modifier = Modifier.weight(1f).height(32.dp).testTag("reject_exp_${exp.id}")
                                    ) {
                                        Text(text = if (language == "AR") "رفض وحذف" else "Reject & Delete", fontSize = 10.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (activeTab == 1) {
                // MARKET LISTINGS/ADS MANAGEMENT PANEL
                val pendingListings = listings.filter { !it.isApproved }
                if (pendingListings.isEmpty()) {
                    item {
                        Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                            Text(
                                text = if (language == "AR") "لا توجد إعلانات معلقة بانتظار الموافقة." else "No pending market listings awaiting approval.",
                                color = Color.Gray,
                                fontSize = 11.sp
                            )
                        }
                    }
                } else {
                    items(pendingListings) { listing ->
                        Card(
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = listing.title, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        Text(text = "${listing.price} | ${listing.location}", fontSize = 10.sp, color = GreenPrimary, fontWeight = FontWeight.SemiBold)
                                        Text(text = "${if (language == "AR") "بواسطة:" else "By:"} ${listing.ownerName}", fontSize = 10.sp, color = Color.Gray)
                                    }
                                    Badge(containerColor = Color(0xFFFFF9C4)) {
                                        Text(text = listing.promotionalTier, fontSize = 8.sp, color = Color.DarkGray, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 4.dp))
                                    }
                                }

                                Text(text = listing.description, fontSize = 11.sp, color = Color.DarkGray, maxLines = 2, overflow = TextOverflow.Ellipsis)

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Button(
                                        onClick = {
                                            viewModel.approveListing(listing.id)
                                            Toast.makeText(context, "Approved listing", Toast.LENGTH_SHORT).show()
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                        modifier = Modifier.weight(1f).height(32.dp).testTag("approve_listing_${listing.id}")
                                    ) {
                                        Text(text = if (language == "AR") "نشر الإعلان" else "Publish/Approve", fontSize = 10.sp)
                                    }

                                    Button(
                                        onClick = {
                                            viewModel.deactivateListing(listing)
                                            Toast.makeText(context, "Removed/Banned non-approved ad", Toast.LENGTH_SHORT).show()
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red.copy(alpha = 0.8f)),
                                        modifier = Modifier.weight(1f).height(32.dp).testTag("reject_listing_${listing.id}")
                                    ) {
                                        Text(text = if (language == "AR") "حذف الإعلان" else "Delete Ad", fontSize = 10.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (activeTab == 2) {
                // JOBS WORKER RECRUITMENT MANAGEMENT PANEL
                val pendingJobs = customJobs.filter { !it.isApproved }
                if (pendingJobs.isEmpty()) {
                    item {
                        Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                            Text(
                                text = if (language == "AR") "لا توجد وظائف معلقة حالياً." else "No pending job openings awaiting review.",
                                color = Color.Gray,
                                fontSize = 11.sp
                            )
                        }
                    }
                } else {
                    items(pendingJobs) { job ->
                        Card(
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(text = job.title, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                Text(text = "${job.location} | ${job.phone}", fontSize = 10.sp, color = GreenPrimary, fontWeight = FontWeight.SemiBold)
                                Text(text = job.description, fontSize = 11.sp, color = Color.DarkGray)

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Button(
                                        onClick = {
                                            viewModel.approveCustomJob(job.id)
                                            Toast.makeText(context, "Custom job approved and is live!", Toast.LENGTH_SHORT).show()
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                        modifier = Modifier.weight(1f).height(32.dp).testTag("approve_job_${job.id}")
                                    ) {
                                        Text(text = if (language == "AR") "قبول الوظيفة" else "Approve Job", fontSize = 10.sp)
                                    }

                                    Button(
                                        onClick = {
                                            viewModel.deleteCustomJob(job.id)
                                            Toast.makeText(context, "Job rejected and deleted", Toast.LENGTH_SHORT).show()
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red.copy(alpha = 0.8f)),
                                        modifier = Modifier.weight(1f).height(32.dp).testTag("reject_job_${job.id}")
                                    ) {
                                        Text(text = if (language == "AR") "رفض وحذف" else "Reject & Delete", fontSize = 10.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (activeTab == 3) {
                // EVENTS COMMUNITY SESSIONS MANAGEMENT PANEL
                val pendingEvts = customEvents.filter { !it.isApproved }
                if (pendingEvts.isEmpty()) {
                    item {
                        Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                            Text(
                                text = if (language == "AR") "لا توجد فعاليات مجتمعية معلقة." else "No pending community events awaiting review.",
                                color = Color.Gray,
                                fontSize = 11.sp
                            )
                        }
                    }
                } else {
                    items(pendingEvts) { evt ->
                        Card(
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = evt.title, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        Text(text = evt.dateLocation, fontSize = 10.sp, color = GreenPrimary, fontWeight = FontWeight.SemiBold)
                                    }
                                    Badge(containerColor = Color.LightGray) {
                                        Text(text = evt.type, fontSize = 8.sp, modifier = Modifier.padding(horizontal = 4.dp))
                                    }
                                }

                                Text(text = evt.description, fontSize = 11.sp, color = Color.DarkGray)

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Button(
                                        onClick = {
                                            viewModel.approveCustomEvent(evt.id)
                                            Toast.makeText(context, "Custom event approved and is live!", Toast.LENGTH_SHORT).show()
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                        modifier = Modifier.weight(1f).height(32.dp).testTag("approve_event_${evt.id}")
                                    ) {
                                        Text(text = if (language == "AR") "قبول الفعالية" else "Approve Event", fontSize = 10.sp)
                                    }

                                    Button(
                                        onClick = {
                                            viewModel.deleteCustomEvent(evt.id)
                                            Toast.makeText(context, "Event rejected and deleted", Toast.LENGTH_SHORT).show()
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red.copy(alpha = 0.8f)),
                                        modifier = Modifier.weight(1f).height(32.dp).testTag("reject_event_${evt.id}")
                                    ) {
                                        Text(text = if (language == "AR") "رفض وحذف" else "Reject & Delete", fontSize = 10.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (activeTab == 4) {
                // PROPOSALS PANEL REVIEW
                if (proposals.isEmpty()) {
                    item {
                        Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                            Text(
                                text = if (language == "AR") "لا توجد عروض أو طلبات تقديم حالية." else "No active job proposals submitted yet.",
                                color = Color.Gray,
                                fontSize = 11.sp
                            )
                        }
                    }
                } else {
                    items(proposals) { prop ->
                        Card(
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = prop.jobTitle, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        Text(text = "${if (language == "AR") "المتقدم:" else "Applicant:"} ${prop.applicantName} (${prop.applicantPhone})", fontSize = 10.sp, color = GreenPrimary, fontWeight = FontWeight.SemiBold)
                                    }
                                    Badge(containerColor = GreenSecondary) {
                                        Text(text = prop.proposedWage, fontSize = 9.sp, color = GreenPrimary, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 4.dp))
                                    }
                                }

                                Text(text = prop.proposalText, fontSize = 11.sp, color = Color.DarkGray)
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Icon(imageVector = Icons.Default.CalendarToday, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(11.dp))
                                    Text(text = "${if (language == "AR") "البدء المتوقع:" else "Expected Start:"} ${prop.startDate}", fontSize = 10.sp, color = Color.Gray)
                                }

                                if (prop.selectedSkills.isNotEmpty()) {
                                    Row(
                                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        prop.selectedSkills.forEach { s ->
                                            Box(
                                                modifier = Modifier
                                                    .background(GreenPrimary.copy(alpha = 0.08f), RoundedCornerShape(4.dp))
                                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                                            ) {
                                                Text(text = s, fontSize = 8.sp, color = GreenPrimary, fontWeight = FontWeight.SemiBold)
                                            }
                                        }
                                    }
                                }

                                Divider(color = Color.LightGray.copy(alpha = 0.3f), modifier = Modifier.padding(vertical = 4.dp))

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Button(
                                        onClick = {
                                            Toast.makeText(context, "Hiring agreement dispatched to ${prop.applicantPhone}!", Toast.LENGTH_SHORT).show()
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                        modifier = Modifier.weight(1f).height(32.dp).testTag("accept_proposal_btn_${prop.id}")
                                    ) {
                                        Text(text = if (language == "AR") "قبول وتوظيف" else "Accept & Hire", fontSize = 10.sp)
                                    }

                                    Button(
                                        onClick = {
                                            viewModel.retractJobProposal(prop.id)
                                            Toast.makeText(context, "Proposal rejected & deleted", Toast.LENGTH_SHORT).show()
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red.copy(alpha = 0.8f)),
                                        modifier = Modifier.weight(1f).height(32.dp).testTag("reject_proposal_btn_${prop.id}")
                                    ) {
                                        Text(text = if (language == "AR") "رفض وحذف" else "Reject & Delete", fontSize = 10.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MyProposalsView(
    viewModel: HawashaViewModel,
    language: String,
    proposals: List<JobProposal>,
    onEditProposal: (JobProposal) -> Unit
) {
    val context = LocalContext.current
    val progress by viewModel.userProgress.collectAsStateWithLifecycle()
    var showLocalCvReaderName by remember { mutableStateOf<String?>(null) }
    var showLocalCvReaderUri by remember { mutableStateOf<String?>(null) }
    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = if (language == "AR") "عروض التقديم المرسلة للوظائف" else "My Sent Job Proposals",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = GreenPrimary
        )
        Spacer(modifier = Modifier.height(12.dp))

        if (proposals.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                    Icon(imageVector = Icons.Default.WorkOutline, contentDescription = "No proposals", tint = Color.Gray, modifier = Modifier.size(54.dp))
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = if (language == "AR") "لم تقم بتقديم أي عروض عمل بعد." else "You haven't submitted any job proposals yet.",
                        color = Color.Gray,
                        fontSize = 12.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(proposals) { prop ->
                    val statusColor = when (prop.status) {
                        "Shortlisted" -> Color(0xFF1976D2)
                        "Accepted", "Approved" -> GreenPrimary
                        "Declined" -> Color.Red
                        else -> Color(0xFFE5A93B) // Pending
                    }
                    val statusBgColor = statusColor.copy(alpha = 0.12f)
                    val statusText = when (prop.status) {
                        "Shortlisted" -> if (language == "AR") "تم الترشيح" else "Shortlisted"
                        "Accepted", "Approved" -> if (language == "AR") "مقبول" else "Accepted"
                        "Declined" -> if (language == "AR") "مرفوض" else "Declined"
                        else -> if (language == "AR") "قيد النظر" else "Pending Review"
                    }

                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, Color.LightGray.copy(alpha = 0.25f), RoundedCornerShape(12.dp))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = prop.jobTitle,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .background(statusBgColor, RoundedCornerShape(4.dp))
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = statusText,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = statusColor
                                        )
                                    }
                                    Badge(containerColor = GreenSecondary) {
                                        Text(
                                            text = prop.proposedWage,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 10.sp,
                                            color = GreenPrimary,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(imageVector = Icons.Default.Person, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(12.dp))
                                Text(text = "${prop.applicantName} (${prop.applicantPhone})", fontSize = 11.sp, color = Color.Gray)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(imageVector = Icons.Default.CalendarToday, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(12.dp))
                                Text(text = (if (language == "AR") "تاريخ البدء: " else "Start Date: ") + prop.startDate, fontSize = 11.sp, color = Color.Gray)
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = Color(0xFFE5A93B), modifier = Modifier.size(12.dp))
                                    Text(
                                        text = if (language == "AR") "الخبرة: ${prop.experienceYears} سنوات" else "Exp: ${prop.experienceYears} Years",
                                        fontSize = 11.sp,
                                        color = Color.Gray
                                    )
                                }
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Icon(imageVector = Icons.Default.Chat, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(12.dp))
                                    Text(
                                        text = if (language == "AR") "التفضيل: ${prop.contactPreference}" else "Pref: ${prop.contactPreference}",
                                        fontSize = 11.sp,
                                        color = Color.Gray
                                    )
                                }
                            }

                            if (prop.proposalText.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = prop.proposalText,
                                    fontSize = 12.sp,
                                    color = Color.DarkGray,
                                    modifier = Modifier
                                        .background(Color.LightGray.copy(alpha = 0.15f), RoundedCornerShape(6.dp))
                                        .padding(8.dp)
                                        .fillMaxWidth()
                                )
                            }

                            if (prop.selectedSkills.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Row(
                                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    prop.selectedSkills.forEach { skill ->
                                        Box(
                                            modifier = Modifier
                                                .background(GreenPrimary.copy(alpha = 0.08f), RoundedCornerShape(6.dp))
                                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                        ) {
                                            Text(text = skill, fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = GreenPrimary)
                                        }
                                    }
                                }
                            }

                            if (prop.cvFileName != null) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(GreenPrimary.copy(alpha = 0.05f), RoundedCornerShape(8.dp))
                                        .border(1.dp, GreenPrimary.copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                                        .padding(8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Description,
                                            contentDescription = "CV",
                                            tint = GreenPrimary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Column {
                                            Text(
                                                text = prop.cvFileName,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.DarkGray,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = if (language == "AR") "السيرة الذاتية المرفقة للوظيفة" else "Attached CV for Application",
                                                fontSize = 9.sp,
                                                color = Color.Gray
                                            )
                                        }
                                    }

                                    TextButton(
                                        onClick = {
                                            showLocalCvReaderName = prop.cvFileName
                                            showLocalCvReaderUri = prop.cvFileUri
                                        },
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
                                        colors = ButtonDefaults.textButtonColors(contentColor = GreenPrimary),
                                        modifier = Modifier.height(30.dp).testTag("proposal_view_cv_${prop.id}")
                                    ) {
                                        Text(text = if (language == "AR") "عرض" else "View", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        viewModel.retractJobProposal(prop.id)
                                        Toast.makeText(
                                            context,
                                            if (language == "AR") "تم سحب العرض وتحديث طلبك بنجاح!" else "Proposal retracted successfully!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    },
                                    border = BorderStroke(1.dp, Color.Red.copy(alpha = 0.5f)),
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.height(30.dp),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp)
                                ) {
                                    Icon(imageVector = Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(text = if (language == "AR") "سحب العرض" else "Retract Proposal", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                Button(
                                    onClick = { onEditProposal(prop) },
                                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.height(30.dp).testTag("edit_proposal_btn_${prop.id}"),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp)
                                ) {
                                    Icon(imageVector = Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(12.dp), tint = Color.White)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(text = if (language == "AR") "تعديل" else "Edit", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                }

                                if (showLocalCvReaderUri != null) {
                                    AlertDialog(
                                        onDismissRequest = {
                                            showLocalCvReaderUri = null
                                            showLocalCvReaderName = null
                                        },
                                        title = {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Description,
                                                    contentDescription = null,
                                                    tint = GreenPrimary,
                                                    modifier = Modifier.size(22.dp)
                                                )
                                                Column {
                                                    Text(
                                                        text = if (language == "AR") "مستعرض السيرة الذاتية" else "CV Document Vault",
                                                        fontSize = 14.sp,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                    Text(
                                                        text = showLocalCvReaderName ?: "CV.pdf",
                                                        fontSize = 10.sp,
                                                        color = Color.Gray,
                                                        maxLines = 1,
                                                        overflow = TextOverflow.Ellipsis
                                                    )
                                                }
                                            }
                                        },
                                        text = {
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .verticalScroll(rememberScrollState())
                                                    .border(1.dp, Color.LightGray.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                                    .background(Color.White)
                                                    .padding(16.dp),
                                                verticalArrangement = Arrangement.spacedBy(12.dp)
                                            ) {
                                                Column(
                                                    horizontalAlignment = Alignment.CenterHorizontally,
                                                    modifier = Modifier.fillMaxWidth()
                                                ) {
                                                    Box(
                                                        modifier = Modifier
                                                            .size(48.dp)
                                                            .clip(CircleShape)
                                                             .background(GreenPrimary.copy(alpha = 0.1f)),
                                                        contentAlignment = Alignment.Center
                                                    ) {
                                                        Text(
                                                            text = progress.username.take(2).uppercase(),
                                                            fontSize = 16.sp,
                                                            fontWeight = FontWeight.Bold,
                                                            color = GreenPrimary
                                                        )
                                                    }
                                                    Spacer(modifier = Modifier.height(6.dp))
                                                    Text(
                                                        text = progress.username,
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = 13.sp,
                                                        color = Color.Black
                                                    )
                                                    Text(
                                                        text = progress.phone,
                                                        fontSize = 10.sp,
                                                        color = Color.Gray
                                                    )
                                                }

                                                Divider(color = Color.LightGray.copy(alpha = 0.4f))

                                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                                    Text(
                                                        text = if (language == "AR") "الملخص المهني • Summary" else "Professional Summary",
                                                        fontSize = 10.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        color = GreenPrimary
                                                    )
                                                    Text(
                                                        text = if (language == "AR") 
                                                            "مهندس وخبير زراعي متخصص في تخطيط المحاصيل، تحسين شبكات الري، وقيادة فرق العمل الحقلية في السودان لحماية وتعزيز الإنتاجية الزراعية."
                                                        else 
                                                            "Dedicated agricultural practitioner specializing in crop coordination, modern irrigation regulation, and leading farm operations to optimize productivity across Sudan.",
                                                        fontSize = 10.sp,
                                                        color = Color.DarkGray,
                                                        lineHeight = 14.sp
                                                    )
                                                }

                                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                                    Text(
                                                        text = if (language == "AR") "الخبرات والمهارات الحقلية" else "Field Skills & Expertise",
                                                        fontSize = 10.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        color = GreenPrimary
                                                    )
                                                    val skillsList = if (language == "AR") {
                                                        listOf("توجيه الحاصدات وصيانتها", "تنظيم معدلات تدفق مياه الري", "إدارة العمليات ومكافحة الآفات", "اللغة الإنجليزية بطلاقة")
                                                     } else {
                                                        listOf("Harvesting machinery calibration", "Irrigation water flow optimization", "Pest control & soil fertility oversight", "Bilingual proficiency")
                                                    }
                                                    skillsList.forEach { skill ->
                                                        Row(
                                                            verticalAlignment = Alignment.CenterVertically,
                                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                                        ) {
                                                            Text(text = "•", color = GreenPrimary, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                                            Text(text = skill, fontSize = 10.sp, color = Color.DarkGray)
                                                        }
                                                    }
                                                }

                                                Card(
                                                    colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.05f)),
                                                    shape = RoundedCornerShape(6.dp),
                                                    modifier = Modifier.fillMaxWidth()
                                                ) {
                                                    Row(
                                                        modifier = Modifier.padding(6.dp),
                                                        verticalAlignment = Alignment.CenterVertically,
                                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                                     ) {
                                                         Icon(
                                                             imageVector = Icons.Default.Star,
                                                             contentDescription = null,
                                                             tint = GreenPrimary,
                                                             modifier = Modifier.size(12.dp)
                                                         )
                                                         Text(
                                                             text = if (language == "AR") "تم التحقق من الوثيقة بأمان عبر سحابة هواشة ✓" else "Document verified via Hawasha Security Scan ✓",
                                                             fontSize = 8.sp,
                                                             fontWeight = FontWeight.SemiBold,
                                                             color = GreenPrimary
                                                         )
                                                     }
                                                 }
                                             }
                                         },
                                         confirmButton = {
                                             Button(
                                                 onClick = {
                                                     showLocalCvReaderUri = null
                                                     showLocalCvReaderName = null
                                                 },
                                                 colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                                 shape = RoundedCornerShape(8.dp)
                                             ) {
                                                 Text(text = if (language == "AR") "إغلاق المستعرض" else "Close Preview")
                                             }
                                         },
                                         shape = RoundedCornerShape(16.dp),
                                         containerColor = MaterialTheme.colorScheme.surface
                                     )
                                 }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ServiceRequestCard(
    request: ServiceRequest,
    isArabic: Boolean,
    onDelete: () -> Unit,
    canRetract: Boolean,
    onChatClick: () -> Unit = {}
) {
    val serviceLabel = when (request.serviceType) {
        "machinery_rental" -> if (isArabic) "🚜 تأجير آليات" else "🚜 Machinery Rental"
        "land_preparation" -> if (isArabic) "🌾 حراثة وتحضير" else "🌾 Land Prep"
        "crop_harvesting" -> if (isArabic) "🌾 حصاد محاصيل" else "🌾 Harvesting"
        "irrigation_setup" -> if (isArabic) "💧 شبكة ري" else "💧 Irrigation"
        "pest_control" -> if (isArabic) "🐛 مكافحة آفات" else "🐛 Pest Control"
        else -> "🛠️ " + (request.serviceTypeCustom.ifBlank { if (isArabic) "طلب خدمة" else "Service" })
    }

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.35f)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .testTag("service_request_card_${request.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .background(GreenPrimary.copy(alpha = 0.08f), RoundedCornerShape(6.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = serviceLabel,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = GreenPrimary
                        )
                    }
                    
                    Badge(
                        containerColor = if (request.status == "PENDING") Color(0xFFFFF3E0) else Color(0xFFE8F5E9),
                        contentColor = if (request.status == "PENDING") Color(0xFFE65100) else Color(0xFF2E7D32)
                    ) {
                        Text(
                            text = if (request.status == "PENDING") {
                                if (isArabic) "نشط" else "ACTIVE"
                            } else {
                                if (isArabic) "مكتمل" else "COMPLETED"
                            },
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                        )
                    }
                }

                Text(
                    text = "${request.budget.toLong()} SDG",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = GreenPrimary
                )
            }

            Text(
                text = request.details,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 15.sp
            )

            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.25f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.Person, contentDescription = null, modifier = Modifier.size(12.dp), tint = Color.Gray)
                        Text(
                            text = request.requesterName,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.DarkGray
                        )
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, modifier = Modifier.size(12.dp), tint = Color.Gray)
                        Text(
                            text = request.location,
                            fontSize = 9.sp,
                            color = Color.Gray
                        )
                    }
                }

                Column(
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.CalendarToday, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(11.dp))
                        Text(
                            text = if (isArabic) "التاريخ: ${request.preferredDate}" else "Date: ${request.preferredDate}",
                            fontSize = 9.sp,
                            color = Color.Gray
                        )
                    }
                    if (canRetract) {
                        Box(
                            modifier = Modifier
                                .background(Color.Red.copy(alpha = 0.08f), RoundedCornerShape(6.dp))
                                .border(1.dp, Color.Red.copy(alpha = 0.15f), RoundedCornerShape(6.dp))
                                .clickable { onDelete() }
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                                .testTag("retract_service_request_button_${request.id}")
                        ) {
                            Text(
                                text = if (isArabic) "سحب الطلب" else "Retract",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Red
                            )
                        }
                    } else {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Chat button!
                            Box(
                                modifier = Modifier
                                    .background(GreenPrimary.copy(alpha = 0.08f), RoundedCornerShape(6.dp))
                                    .border(1.dp, GreenPrimary.copy(alpha = 0.15f), RoundedCornerShape(6.dp))
                                    .clickable { onChatClick() }
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                                    .testTag("service_request_chat_btn_${request.id}")
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Forum,
                                        contentDescription = "Chat",
                                        tint = GreenPrimary,
                                        modifier = Modifier.size(11.dp)
                                    )
                                    Text(
                                        text = if (isArabic) "مراسلة" else "Chat",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = GreenPrimary
                                    )
                                }
                            }

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(imageVector = Icons.Default.Phone, contentDescription = "Phone", tint = GreenPrimary, modifier = Modifier.size(12.dp))
                                Text(
                                    text = request.phone,
                                    fontSize = 9.sp,
                                    color = GreenPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun DirectChatsScreen(viewModel: HawashaViewModel, language: String) {
    val isArabic = language == "AR"
    val directMessages by viewModel.directMessages.collectAsStateWithLifecycle()
    val activePhone by viewModel.activeChatPartnerPhone.collectAsStateWithLifecycle()
    val activeName by viewModel.activeChatPartnerName.collectAsStateWithLifecycle()

    // Group messages by chatPartnerPhone to get lists of chats
    val chatRooms = remember(directMessages) {
        directMessages.groupBy { it.chatPartnerPhone }.map { (phone, msgs) ->
            val partnerName = msgs.firstOrNull { it.sender == "PARTNER" }?.chatPartnerName 
                ?: msgs.firstOrNull()?.chatPartnerName 
                ?: "Contractor / Seller"
            val lastMsg = msgs.last()
            partnerName to (phone to lastMsg)
        }.sortedByDescending { it.second.second.timestamp }
    }

    val formatTime = remember(language) {
        { timestamp: Long ->
            val diff = System.currentTimeMillis() - timestamp
            val diffMins = diff / (60 * 1000)
            val diffHours = diff / (60 * 60 * 1000)
            when {
                diffMins < 1 -> if (isArabic) "الآن" else "Just now"
                diffMins < 60 -> if (isArabic) "قبل $diffMins د" else "${diffMins}m ago"
                diffHours < 24 -> if (isArabic) "قبل $diffHours س" else "${diffHours}h ago"
                else -> {
                    val sdf = java.text.SimpleDateFormat("hh:mm a", java.util.Locale.getDefault())
                    sdf.format(java.util.Date(timestamp))
                }
            }
        }
    }

    val activePhoneVal = activePhone
    val activeNameVal = activeName

    if (activePhoneVal != null && activeNameVal != null) {
        // Direct Thread View (A lovely, modern messaging interface)
        val conversationMessages = directMessages.filter { it.chatPartnerPhone == activePhoneVal }
        var messageInput by remember { mutableStateOf("") }
        val listState = androidx.compose.foundation.lazy.rememberLazyListState()

        var attachmentUriState by remember { mutableStateOf<String?>(null) }
        var attachmentTypeState by remember { mutableStateOf<String?>(null) }
        var showAttachmentSelector by remember { mutableStateOf(false) }
        var showEmojiKeyboard by remember { mutableStateOf(false) }

        val imagePickerLauncher = androidx.activity.compose.rememberLauncherForActivityResult(
            contract = androidx.activity.result.contract.ActivityResultContracts.GetContent()
        ) { uri ->
            uri?.let {
                attachmentUriState = it.toString()
                attachmentTypeState = "IMAGE"
                showAttachmentSelector = false
            }
        }

        // Auto Scroll to last message on load/new message
        LaunchedEffect(conversationMessages.size) {
            if (conversationMessages.isNotEmpty()) {
                listState.animateScrollToItem(conversationMessages.size - 1)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Thread Header
            Card(
                colors = CardDefaults.cardColors(containerColor = GreenPrimary),
                shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IconButton(
                            onClick = { viewModel.setActiveChat(null, null) },
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(
                                imageVector = if (isArabic) Icons.Default.ChevronRight else Icons.Default.ChevronLeft,
                                contentDescription = "back",
                                tint = Color.White
                            )
                        }
                        
                        // Avatar placeholder
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = activeNameVal.take(1).uppercase(),
                                color = Color.White,
                                fontWeight = FontWeight.Black,
                                fontSize = 16.sp
                            )
                        }

                        Column {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = activeNameVal,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    fontFamily = com.example.ui.theme.CairoFontFamily
                                )
                                // Active status indicator
                                Box(
                                    modifier = Modifier
                                        .size(7.dp)
                                        .background(Color(0xFF4CAF50), CircleShape)
                                )
                            }
                            Text(
                                text = if (isArabic) "نشط الآن • $activePhoneVal" else "Active now • $activePhoneVal",
                                color = Color.White.copy(alpha = 0.85f),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    // Direct Interactive Action Buttons Header (Dial or Delete)
                    val context = LocalContext.current
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = {
                                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$activePhoneVal"))
                                try { context.startActivity(intent) } catch(e: Exception) {}
                            },
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color.White.copy(alpha = 0.15f), CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Call,
                                contentDescription = "Call partner",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }

                        IconButton(
                            onClick = {
                                viewModel.deleteDirectChat(activePhoneVal)
                                viewModel.setActiveChat(null, null)
                                Toast.makeText(context, if (isArabic) "تم حذف المحادثة" else "Conversation deleted", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color.White.copy(alpha = 0.15f), CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete chat",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }

            // Message Stream Bubble flow
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(conversationMessages) { msg ->
                    val isMe = msg.sender == "FARMER"
                    
                    // Separate English and Arabic parts for cleaner look if separated by '|'
                    val rawText = msg.text
                    val displayedText = if (rawText.contains(" | ")) {
                        val parts = rawText.split(" | ")
                        if (isArabic) parts.last() else parts.first()
                    } else {
                        rawText
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start
                    ) {
                        Card(
                            shape = RoundedCornerShape(
                                topStart = 14.dp,
                                topEnd = 14.dp,
                                bottomStart = if (isMe) 14.dp else 2.dp,
                                bottomEnd = if (isMe) 2.dp else 14.dp
                            ),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isMe) GreenPrimary else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.61f)
                            ),
                            border = if (isMe) null else BorderStroke(0.6.dp, Color.LightGray.copy(alpha = 0.4f)),
                            modifier = Modifier.widthIn(max = 290.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                // Render attachment if present
                                if (msg.attachmentUri != null) {
                                    val attType = msg.attachmentType
                                    if (attType == "IMAGE") {
                                        AsyncImage(
                                            model = msg.attachmentUri,
                                            contentDescription = "Attachment Image",
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .heightIn(max = 180.dp)
                                                .clip(RoundedCornerShape(8.dp)),
                                            contentScale = androidx.compose.ui.layout.ContentScale.Crop
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                    } else if (attType == "LOCATION") {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(Color.Black.copy(alpha = 0.08f), RoundedCornerShape(8.dp))
                                                .padding(6.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.LocationOn,
                                                tint = if (isMe) Color.White else GreenPrimary,
                                                contentDescription = null,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Column {
                                                Text(
                                                    text = if (isArabic) "موقع الحواشة المرفق" else "Farm Location Pin",
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (isMe) Color.White else GreenPrimary,
                                                    fontFamily = com.example.ui.theme.CairoFontFamily
                                                )
                                                Text(
                                                    text = msg.attachmentUri,
                                                    fontSize = 8.sp,
                                                    maxLines = 1,
                                                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                                                    color = if (isMe) Color.White.copy(alpha = 0.82f) else Color.DarkGray
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                    } else if (attType == "DOCUMENT") {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(Color.Black.copy(alpha = 0.08f), RoundedCornerShape(8.dp))
                                                .padding(6.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Description,
                                                tint = if (isMe) Color.White else GreenPrimary,
                                                contentDescription = null,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Column {
                                                Text(
                                                    text = if (isArabic) "تقرير فني / شهادة جودة" else "Quality/Technical Document",
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (isMe) Color.White else GreenPrimary,
                                                    fontFamily = com.example.ui.theme.CairoFontFamily
                                                )
                                                Text(
                                                    text = msg.attachmentUri,
                                                    fontSize = 8.sp,
                                                    maxLines = 1,
                                                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                                                    color = if (isMe) Color.White.copy(alpha = 0.82f) else Color.DarkGray
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                    }
                                }

                                if (displayedText.trim().isNotEmpty()) {
                                    Text(
                                        text = displayedText,
                                        fontSize = 13.sp,
                                        color = if (isMe) Color.White else MaterialTheme.colorScheme.onSurface,
                                        lineHeight = 18.sp
                                    )
                                }
                                Text(
                                    text = formatTime(msg.timestamp),
                                    fontSize = 8.sp,
                                    color = if (isMe) Color.White.copy(alpha = 0.6f) else Color.Gray,
                                    modifier = Modifier.align(Alignment.End)
                                )
                            }
                        }
                    }
                }
            }

            // Bottom interface panel
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
            ) {
                // Quick negotiation suggestions (Pills scroll row)
                val quickSuggestions = if (isArabic) {
                    listOf(
                        "🌾 ما هو السعر النهائي؟",
                        "📍 أين مكان التسليم بالتفصيل؟",
                        "📸 هل يمكن إرسال صور حية إضافية؟",
                        "🤝 أنا موافق ومستعد لإتمام الصفقة."
                    )
                } else {
                    listOf(
                        "🌾 What is the final price?",
                        "📍 Where is the delivery point?",
                        "📸 Send more active photos, please.",
                        "🤝 I am ready to close the deal."
                    )
                }

                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(end = 12.dp)
                ) {
                    items(quickSuggestions) { text ->
                        Box(
                            modifier = Modifier
                                .background(GreenPrimary.copy(alpha = 0.1f), RoundedCornerShape(16.dp))
                                .border(1.dp, GreenPrimary.copy(alpha = 0.25f), RoundedCornerShape(16.dp))
                                .clickable {
                                    messageInput = text
                                }
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = text,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = GreenPrimary,
                                fontFamily = com.example.ui.theme.CairoFontFamily
                            )
                        }
                    }
                }

                HorizontalDivider(color = Color.LightGray.copy(alpha = 0.2f))

                // Collapsible Attachment Selector
                if (showAttachmentSelector) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f))
                            .padding(vertical = 12.dp)
                    ) {
                        Text(
                            text = if (isArabic) "اختر ملفاً أو مستنداً حقلياً مرفقاً:" else "Select a farm document or attachment:",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.DarkGray,
                            modifier = Modifier.padding(horizontal = 16.dp).padding(bottom = 8.dp),
                            fontFamily = com.example.ui.theme.CairoFontFamily
                        )

                        LazyRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            contentPadding = PaddingValues(horizontal = 16.dp)
                        ) {
                            // Option 1: Live device gallery image pick
                            item {
                                Card(
                                    onClick = {
                                        try {
                                            imagePickerLauncher.launch("image/*")
                                        } catch (e: Exception) {
                                            attachmentUriState = "https://images.unsplash.com/photo-1592982537447-7440770cbfc9?auto=format"
                                            attachmentTypeState = "IMAGE"
                                            showAttachmentSelector = false
                                        }
                                    },
                                    shape = RoundedCornerShape(10.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    modifier = Modifier.width(130.dp),
                                    border = BorderStroke(0.6.dp, Color.LightGray)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Image,
                                            contentDescription = null,
                                            tint = GreenPrimary,
                                            modifier = Modifier.size(22.dp)
                                        )
                                        Text(
                                            text = if (isArabic) "صور الهاتف" else "Device Gallery",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            fontFamily = com.example.ui.theme.CairoFontFamily
                                        )
                                        Text(
                                            text = if (isArabic) "اختيار صورة حية" else "Pick real image",
                                            fontSize = 8.sp,
                                            color = Color.Gray,
                                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                                        )
                                    }
                                }
                            }

                            // Option 2: Soil Quality Certificate template
                            item {
                                Card(
                                    onClick = {
                                        attachmentUriState = "Soil_Analysis_Report_Madani_2026.pdf"
                                        attachmentTypeState = "DOCUMENT"
                                        showAttachmentSelector = false
                                    },
                                    shape = RoundedCornerShape(10.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    modifier = Modifier.width(130.dp),
                                    border = BorderStroke(0.6.dp, Color.LightGray)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Description,
                                            contentDescription = null,
                                            tint = Color(0xFFFF9800),
                                            modifier = Modifier.size(22.dp)
                                        )
                                        Text(
                                            text = if (isArabic) "تحليل التربة" else "Soil Analysis",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            fontFamily = com.example.ui.theme.CairoFontFamily
                                        )
                                        Text(
                                            text = if (isArabic) "شهادة خصوبة التربة" else "Fertility report PDF",
                                            fontSize = 8.sp,
                                            color = Color.Gray,
                                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                                        )
                                    }
                                }
                            }

                            // Option 3: Standard Organic Harvest Certificate template
                            item {
                                Card(
                                    onClick = {
                                        attachmentUriState = "Sorghum_Quality_Certificate_Gezira.pdf"
                                        attachmentTypeState = "DOCUMENT"
                                        showAttachmentSelector = false
                                    },
                                    shape = RoundedCornerShape(10.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    modifier = Modifier.width(130.dp),
                                    border = BorderStroke(0.6.dp, Color.LightGray)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Description,
                                            contentDescription = null,
                                            tint = Color(0xFF3F51B5),
                                            modifier = Modifier.size(22.dp)
                                        )
                                        Text(
                                            text = if (isArabic) "شهادة الجودة" else "Quality Cert",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            fontFamily = com.example.ui.theme.CairoFontFamily
                                        )
                                        Text(
                                            text = if (isArabic) "مستند فحص فني معتمد" else "Technical inspection PDF",
                                            fontSize = 8.sp,
                                            color = Color.Gray,
                                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                                        )
                                    }
                                }
                            }

                            // Option 4: Farm location pin coordinate
                            item {
                                Card(
                                    onClick = {
                                        attachmentUriState = "Wad Madani Crop Field (14°24'08\"N, 33°30'55\"E)"
                                        attachmentTypeState = "LOCATION"
                                        showAttachmentSelector = false
                                    },
                                    shape = RoundedCornerShape(10.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    modifier = Modifier.width(130.dp),
                                    border = BorderStroke(0.6.dp, Color.LightGray)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.LocationOn,
                                            contentDescription = null,
                                            tint = Color(0xFFE91E63),
                                            modifier = Modifier.size(22.dp)
                                        )
                                        Text(
                                            text = if (isArabic) "إحداثيات الحقل" else "Field GPS Pin",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            fontFamily = com.example.ui.theme.CairoFontFamily
                                        )
                                        Text(
                                            text = if (isArabic) "موقع حواشة مدني" else "Madani Farm coordinates",
                                            fontSize = 8.sp,
                                            color = Color.Gray,
                                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Active Attachment Preview Bar
                if (attachmentUriState != null) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val isImage = attachmentTypeState == "IMAGE"
                            val icon = if (isImage) Icons.Default.Image else if (attachmentTypeState == "LOCATION") Icons.Default.LocationOn else Icons.Default.Description
                            Icon(icon, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                            Column {
                                Text(
                                    text = if (isArabic) "مرفق جاهز للإرسال" else "Attachment ready to send",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = GreenPrimary,
                                    fontFamily = com.example.ui.theme.CairoFontFamily
                                )
                                Text(
                                    text = attachmentUriState ?: "",
                                    fontSize = 8.sp,
                                    color = Color.Gray,
                                    maxLines = 1,
                                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                                    modifier = Modifier.widthIn(max = 240.dp)
                                )
                            }
                        }
                        IconButton(
                            onClick = {
                                attachmentUriState = null
                                attachmentTypeState = null
                            },
                            modifier = Modifier.size(24.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Remove attachment",
                                tint = Color.Red,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }

                // Input Row at the bottom
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .imePadding()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    // Toggle attachment selector "+" button
                    IconButton(
                        onClick = {
                            showAttachmentSelector = !showAttachmentSelector
                            showEmojiKeyboard = false
                        },
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                if (showAttachmentSelector) GreenPrimary.copy(alpha = 0.15f) else Color.Transparent,
                                CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Attach Options",
                            tint = GreenPrimary,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    // Toggle Agri-Emoji Drawer button
                    IconButton(
                        onClick = {
                            showEmojiKeyboard = !showEmojiKeyboard
                            showAttachmentSelector = false
                        },
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                if (showEmojiKeyboard) GreenPrimary.copy(alpha = 0.15f) else Color.Transparent,
                                CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Mood,
                            contentDescription = "Choose Agri Emoji",
                            tint = GreenPrimary,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    OutlinedTextField(
                        value = messageInput,
                        onValueChange = { messageInput = it },
                        placeholder = {
                            Text(
                                text = if (isArabic) "اكتب رسالة مباشرة للمعلن..." else "Tell contractor or seller directly...",
                                fontSize = 11.sp
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("direct_chat_input"),
                        shape = RoundedCornerShape(24.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GreenPrimary,
                            unfocusedBorderColor = Color.LightGray
                        ),
                        maxLines = 3,
                        singleLine = false
                    )

                    IconButton(
                        onClick = {
                            if (messageInput.trim().isNotEmpty() || attachmentUriState != null) {
                                viewModel.sendDirectMessage(
                                    partnerName = activeNameVal,
                                    partnerPhone = activePhoneVal,
                                    text = messageInput,
                                    attachmentUri = attachmentUriState,
                                    attachmentType = attachmentTypeState
                                )
                                messageInput = ""
                                attachmentUriState = null
                                attachmentTypeState = null
                                showEmojiKeyboard = false
                                showAttachmentSelector = false
                            }
                        },
                        modifier = Modifier
                            .size(44.dp)
                            .background(GreenPrimary, CircleShape)
                            .testTag("direct_chat_send_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = "Send message",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Collapsible Contextual Agri-Emoji Keyboard Drawer
                if (showEmojiKeyboard) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f))
                            .padding(vertical = 12.dp)
                    ) {
                        // Agri & Trade Curated Emojis row
                        Text(
                            text = if (isArabic) "رموز المزارع والتجارة المباشرة:" else "Farm & Trade Emojis:",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = GreenPrimary,
                            modifier = Modifier.padding(horizontal = 16.dp).padding(bottom = 6.dp),
                            fontFamily = com.example.ui.theme.CairoFontFamily
                        )

                        val agriEmojis = listOf("🌾", "🚜", "🐂", "🌱", "🍎", "🤝", "📦", "💰", "🚚", "💧", "🌴", "🌽", "🐑", "🐐", "🏡", "📈", "💬")
                        val standardEmojis = listOf("😊", "😂", "😍", "👍", "🙌", "👏", "🙏", "🎉", "🔥", "🌟", "❤️", "✔️", "🆗", "🚫", "☎️")

                        LazyRow(
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            contentPadding = PaddingValues(horizontal = 16.dp)
                        ) {
                            items(agriEmojis) { emoji ->
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(8.dp))
                                        .clickable {
                                            messageInput += emoji
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = emoji, fontSize = 20.sp)
                                }
                            }
                        }

                        Text(
                            text = if (isArabic) "الوجوه والرموز التعبيرية الأساسية:" else "Standard Expressions & Reaction Emojis:",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.DarkGray,
                            modifier = Modifier.padding(horizontal = 16.dp).padding(bottom = 6.dp),
                            fontFamily = com.example.ui.theme.CairoFontFamily
                        )

                        LazyRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            contentPadding = PaddingValues(horizontal = 16.dp)
                        ) {
                            items(standardEmojis) { emoji ->
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(8.dp))
                                        .clickable {
                                            messageInput += emoji
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = emoji, fontSize = 20.sp)
                                }
                            }
                        }
                    }
                }
            }
        }
    } else {
        // Chat Inbox / Rooms List View
        val context = LocalContext.current
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = if (isArabic) "📬 صندوق الوارد والرسائل المباشرة" else "📬 Inbox & Direct Negotiations",
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = GreenPrimary,
                fontFamily = com.example.ui.theme.CairoFontFamily
            )

            Text(
                text = if (isArabic) "تواصل بشكل مباشر وسريع وآمن مع أصحاب العروض أو طالبي الخدمات داخل مجتمع مزارعي حواشة." 
                       else "Negotiate prices, check stock availability, and secure logistics in real-time with other farmers.",
                fontSize = 12.sp,
                color = Color.Gray,
                lineHeight = 16.sp
            )

            if (chatRooms.isEmpty()) {
                // Hospitality empty state with graphic call-out
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = GreenPrimary.copy(alpha = 0.03f)),
                    border = BorderStroke(1.dp, GreenPrimary.copy(alpha = 0.1f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Forum,
                            contentDescription = "No chats",
                            tint = Color.LightGray,
                            modifier = Modifier.size(56.dp)
                        )
                        Text(
                            text = if (isArabic) "صندوق الوارد فارغ حالياً" else "Your Inbox is Tidy and Empty",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (isArabic) "تصفح معروضات السوق أو الخدمات الزراعية المتاحة، واضغط على زر المراسلة داخل التطبيق لبدء مفاوضاتك الأولى!" 
                                   else "Browse listings in the market or check service requests, then click 'Chat In-App' to make your first offer directly!",
                            fontSize = 11.sp,
                            color = Color.Gray,
                            textAlign = TextAlign.Center,
                            lineHeight = 16.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Button(
                            onClick = { viewModel.navigateTo("market") },
                            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(if (isArabic) "تصفح السوق الآن" else "Explore Marketplace", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            } else {
                // Chats Inbox List
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(chatRooms) { (partnerName, phoneWithLastMsg) ->
                        val (phone, lastMsg) = phoneWithLastMsg
                        val displayMsgText = if (lastMsg.text.contains(" | ")) {
                            val parts = lastMsg.text.split(" | ")
                            if (isArabic) parts.last() else parts.first()
                        } else {
                            lastMsg.text
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.setActiveChat(phone, partnerName) }
                                .testTag("chat_room_item_$phone"),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.25f))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Avatar Circle
                                Box(
                                    modifier = Modifier
                                        .size(46.dp)
                                        .clip(CircleShape)
                                        .background(GreenPrimary.copy(alpha = 0.1f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = partnerName.take(1).uppercase(),
                                        color = GreenPrimary,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 17.sp
                                    )
                                    // A small green active dot at the bottom right of the avatar
                                    Box(
                                        modifier = Modifier
                                            .size(10.dp)
                                            .align(Alignment.BottomEnd)
                                            .background(Color.White, CircleShape)
                                            .padding(1.5.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .background(Color(0xFF4CAF50), CircleShape)
                                        )
                                    }
                                }

                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = partnerName,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            fontFamily = com.example.ui.theme.CairoFontFamily
                                        )
                                        Text(
                                            text = formatTime(lastMsg.timestamp),
                                            fontSize = 9.sp,
                                            color = Color.Gray
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = displayMsgText,
                                            fontSize = 12.sp,
                                            color = Color.Gray,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                        
                                        // Quick delete button on the list item
                                        IconButton(
                                            onClick = {
                                                viewModel.deleteDirectChat(phone)
                                                Toast.makeText(context, if (isArabic) "تم مسح المحادثة" else "Conversation cleared", Toast.LENGTH_SHORT).show()
                                            },
                                            modifier = Modifier.size(24.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Delete,
                                                contentDescription = "Delete",
                                                tint = Color.Gray.copy(alpha = 0.6f),
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
