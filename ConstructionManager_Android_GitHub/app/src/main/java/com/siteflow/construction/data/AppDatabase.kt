package com.siteflow.construction.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        UserEntity::class, ProjectEntity::class, StockEntity::class, DeliveryEntity::class,
        SubcontractorEntity::class, FinanceEntity::class, MeetingEntity::class, LocationEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dao(): ConstructionDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase = INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "siteflow_construction.db"
            ).addCallback(object : Callback() {
                override fun onCreate(db: SupportSQLiteDatabase) {
                    super.onCreate(db)
                    CoroutineScope(Dispatchers.IO).launch {
                        seedTemplateData(getInstance(context).dao())
                    }
                }
            }).build().also { INSTANCE = it }
        }

        private suspend fun seedTemplateData(dao: ConstructionDao) {
            dao.upsertUser(UserEntity("U001", "রহিম", "Admin", "rahim@example.com"))
            dao.upsertUser(UserEntity("U002", "করিম", "Partner", "karim@example.com"))
            dao.upsertUser(UserEntity("U003", "আলম", "Manager", "alam@example.com"))
            dao.upsertUser(UserEntity("U004", "জামিল", "Staff", "jamil@example.com", "P001", "Route A"))

            dao.upsertProject(ProjectEntity("P001", "সাইট A", "ঢাকা", "রডিং", "জামিল, আলম"))
            dao.upsertProject(ProjectEntity("P002", "সাইট B", "গাজীপুর", "ইটের কাজ", "জামিল"))

            dao.upsertStock(StockEntity("M001", "সিমেন্ট", 500, "সাইট A", "In Stock"))
            dao.upsertStock(StockEntity("M002", "রড", 200, "সাইট B", "Low Stock"))

            dao.upsertDelivery(DeliveryEntity("D001", "রহিম", "সাপ্লায়ার1", "P001", "Arrived"))
            dao.upsertDelivery(DeliveryEntity("D002", "করিম", "সাপ্লায়ার2", "P002", "Pending"))

            dao.upsertSubcontractor(SubcontractorEntity(name = "সাব A", mobile = "017xxxxxxx", payment = 5000.0, work = "ইটের কাজ", projectId = "P002"))
            dao.upsertSubcontractor(SubcontractorEntity(name = "সাব B", mobile = "018xxxxxxx", payment = 3000.0, work = "রডিং", projectId = "P001"))

            dao.upsertFinance(FinanceEntity(staffId = "U004", cashInHand = 2000.0, notes = "সাইট A কাজ", profitLoss = 5000.0))
            dao.upsertFinance(FinanceEntity(staffId = "U003", cashInHand = 1500.0, notes = "সাইট B কাজ", profitLoss = 3000.0))

            dao.upsertMeeting(MeetingEntity(title = "নিরাপত্তা মিটিং", date = "2025-10-28", notes = "হেলমেট চেক", projectId = "P001"))
            dao.upsertMeeting(MeetingEntity(title = "পরিকল্পনা পর্যালোচনা", date = "2025-10-29", notes = "মালামাল প্ল্যান", projectId = "P002"))

            dao.insertLocation(LocationEntity(staffId = "U004", lat = 23.8103, lng = 90.4125, timestamp = "2025-10-26 09:00"))
            dao.insertLocation(LocationEntity(staffId = "U003", lat = 23.811, lng = 90.413, timestamp = "2025-10-26 09:05"))
        }
    }
}
