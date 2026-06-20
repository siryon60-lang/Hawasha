package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Listing::class, Expert::class, Message::class, UserProgress::class, ServiceRequest::class, DirectMessage::class], version = 7, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dao(): HawashaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "hawasha_database"
                )
                .fallbackToDestructiveMigration()
                .addCallback(AppDatabaseCallback(scope))
                .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class AppDatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateDatabase(database.dao())
                }
            }
        }

        suspend fun populateDatabase(dao: HawashaDao) {
            // Pre-populate Experts
            val initialExperts = listOf(
                Expert(
                    id = 1,
                    nameEn = "Dr. Ahmed Khalid",
                    nameAr = "د. أحمد خالد",
                    specialtyEn = "Veterinary Surgeon",
                    specialtyAr = "جراح بيطري",
                    bioEn = "Expert veterinarian with over 10 years of experience in livestock health, diagnostics, and surgical interventions.",
                    bioAr = "طبيب بيطري خبير يتمتع بخبرة تزيد عن 10 سنوات في صحة المواشي والتشخيص والعمليات الجراحية.",
                    locationEn = "Khartoum, Sudan",
                    locationAr = "الخرطوم، السودان",
                    rating = 4.9,
                    experienceYears = 10,
                    avatarDrawable = "dr_ahmed"
                ),
                Expert(
                    id = 2,
                    nameEn = "Eng. Sara Omar",
                    nameAr = "م. سارة عمر",
                    specialtyEn = "Crop Protection Specialist",
                    specialtyAr = "أخصائية وقاية محاصيل",
                    bioEn = "Professional agronomist specializing in organic pest control, soil pathology, and crop yield optimization.",
                    bioAr = "أخصائية زراعية محترفة متخصصة في مكافحة الآفات العضوية، وأمراض التربة، وتحسين إنتاج المحاصيل.",
                    locationEn = "Al Jazirah, Sudan",
                    locationAr = "الجزيرة، السودان",
                    rating = 4.7,
                    experienceYears = 8,
                    avatarDrawable = "eng_sara"
                ),
                Expert(
                    id = 3,
                    nameEn = "Eng. Osman Ali",
                    nameAr = "م. عثمان علي",
                    specialtyEn = "Irrigation Engineer",
                    specialtyAr = "مهندس ري ومساحة",
                    bioEn = "Expert in designing drip and modern irrigation systems, specialized in water management for large Sudanese schemes.",
                    bioAr = "خبير في تصميم نظم الري الحديث والتنقيط، متخصص في إدارة المياه للمشاريع الزراعية السودانية الكبرى.",
                    locationEn = "Ad Damer, Sudan",
                    locationAr = "الدامر، السودان",
                    rating = 4.8,
                    experienceYears = 12,
                    avatarDrawable = "eng_osman"
                )
            )
            dao.insertExperts(initialExperts)

            // Pre-populate some listings
            val initialListings = listOf(
                Listing(
                    id = 1,
                    title = "Tractor John Deere 2023 | تراكتور جون دير ٢٠٢٣",
                    description = "Excellent condition John Deere tractor, ready for harvesting. Located in Al Jazirah. / جرار جون دير بحالة ممتازة وجاهز للحصاد، متواجد في الجزيرة مدني.",
                    price = 15500000.0,
                    category = "machinery",
                    location = "Al Jazirah, Wad Madani | الجزيرة، مدني",
                    promotionalTier = "GOLD",
                    phone = "+249912345601",
                    ownerName = "Babiker",
                    imageUrl = "tractor_john_deere"
                ),
                Listing(
                    id = 2,
                    title = "Hybrid Cattle Herd (10 Heads) | قطيع أبقار هجين (١٠ رؤوس)",
                    description = "Highly productive dairy cows in Shendi. Good health, fully vaccinated. / أبقار حلوب عالية الإنتاجية في شندي، بصحة جيدة ومطعمة بالكامل.",
                    price = 8200000.0,
                    category = "livestock",
                    location = "River Nile, Shendi | نهر النيل، شندي",
                    promotionalTier = "SILVER",
                    phone = "+249912345602",
                    ownerName = "Al-Tahir",
                    imageUrl = "hybrid_cattle"
                ),
                Listing(
                    id = 3,
                    title = "First-Class Tabat Sorghum (50 Bags) | ذرة طابت درجة أولى (٥٠ جوال)",
                    description = "Premium quality sorghum from Al Qadarif. Sun-dried, ready for shipping. / ذرة طابت عالية الجودة من القضارف، مجففة تحت الشمس وجاهزة للشحن.",
                    price = 2400000.0,
                    category = "crops",
                    location = "Al Qadarif | القضارف",
                    promotionalTier = "FREE",
                    phone = "+249912345603",
                    ownerName = "Awad",
                    imageUrl = "tabat_sorghum"
                )
            )
            for (listing in initialListings) {
                dao.insertListing(listing)
            }

            // Pre-populate user progress
            dao.saveUserProgress(
                UserProgress(
                    userId = "default_user",
                    appliedJobs = "",
                    appliedEvents = "",
                    accountTier = "FREE"
                )
            )

            // Pre-populate some service requests
            val initialRequests = listOf(
                ServiceRequest(
                    id = 1,
                    requesterName = "Al-Amin Al-Hadi",
                    phone = "+249912341234",
                    serviceType = "land_preparation",
                    serviceTypeCustom = "",
                    location = "Al Jazirah, Wad Madani | الجزيرة، مدني",
                    details = "Plowing, ridging, and leveling 20 feddans for premium sorghum cultivation. Prefer heavy industrial disc plow. / حراثة وتجهيز وجدول ٢٠ فدان من أجل زراعة ذرة طابت، يفضل محراث قرصي ثقيل.",
                    preferredDate = "2026-06-25",
                    budget = 350000.0,
                    status = "PENDING"
                ),
                ServiceRequest(
                    id = 2,
                    requesterName = "Musa Ibrahim",
                    phone = "+249911122223",
                    serviceType = "machinery_rental",
                    serviceTypeCustom = "",
                    location = "Al Qadarif | القضارف",
                    details = "Urgent high-capacity harvester rental for sesame fields, estimated 3 working days. / مطلوب تأجير حصادة آلية للسمسم، العمل المقدر حوالي ٣ أيام عمل زراعي.",
                    preferredDate = "2026-07-05",
                    budget = 1200000.0,
                    status = "PENDING"
                ),
                ServiceRequest(
                    id = 3,
                    requesterName = "Khalid Bashir",
                    phone = "+249923456789",
                    serviceType = "irrigation_setup",
                    serviceTypeCustom = "",
                    location = "River Nile, Shendi | نهر النيل، شندي",
                    details = "Setting up a drip irrigation system with filters and control valves for a fruit orchard (5 feddans). / تصميم وتركيب شبكة ري بالتنقيط كاملة مع الفلاتر والمحابس لبستان مانجو بمساحة ه فدادين.",
                    preferredDate = "2026-06-30",
                    budget = 850000.0,
                    status = "PENDING"
                )
            )
            for (req in initialRequests) {
                dao.insertServiceRequest(req)
            }

            // Pre-populate some direct messages between user and sellers
            val initialDirectMessages = listOf(
                DirectMessage(
                    id = 1,
                    chatPartnerName = "Babiker",
                    chatPartnerPhone = "+249912345601",
                    sender = "FARMER",
                    text = "Hello Babiker, is the John Deere Tractor available for rental next week? | مرحباً بابكر، هل جرار جون دير متاح للإيجار الأسبوع القادم؟",
                    timestamp = System.currentTimeMillis() - 3600000 * 2
                ),
                DirectMessage(
                    id = 2,
                    chatPartnerName = "Babiker",
                    chatPartnerPhone = "+249912345601",
                    sender = "PARTNER",
                    text = "Welcome brother! Yes, the tractor is fully serviced and ready. Which area in Al Jazirah are you located? | مرحباً بك يا أخي! نعم، الجرار جاهز ومصان بالكامل. في أي منطقة بالجزيرة تقع مزرعتك؟",
                    timestamp = System.currentTimeMillis() - 1800000
                ),
                DirectMessage(
                    id = 3,
                    chatPartnerName = "Al-Tahir",
                    chatPartnerPhone = "+249912345602",
                    sender = "PARTNER",
                    text = "Peace be upon you, I saw your inquiry about the hybrid cattle herd. They are fully vaccinated and ready to view in Shendi. | السلام عليكم يا أخي، بخصوص قطيع الأبقار الحلوب الهجين، هي مطعمة بالكامل وجاهزة للمعاينة في شندي.",
                    timestamp = System.currentTimeMillis() - 7200000
                )
            )
            for (msg in initialDirectMessages) {
                dao.insertDirectMessage(msg)
            }
        }
    }
}
