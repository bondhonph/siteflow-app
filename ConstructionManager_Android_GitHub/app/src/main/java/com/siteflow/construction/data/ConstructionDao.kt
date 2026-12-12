package com.siteflow.construction.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ConstructionDao {
    // Users
    @Query("SELECT * FROM users ORDER BY id") fun getUsers(): Flow<List<UserEntity>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsertUser(user: UserEntity)
    @Delete suspend fun deleteUser(user: UserEntity)

    // Projects
    @Query("SELECT * FROM projects ORDER BY id") fun getProjects(): Flow<List<ProjectEntity>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsertProject(project: ProjectEntity)
    @Delete suspend fun deleteProject(project: ProjectEntity)

    // Stock
    @Query("SELECT * FROM stock ORDER BY id") fun getStock(): Flow<List<StockEntity>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsertStock(item: StockEntity)
    @Delete suspend fun deleteStock(item: StockEntity)

    // Delivery
    @Query("SELECT * FROM delivery ORDER BY vehicleNo") fun getDeliveries(): Flow<List<DeliveryEntity>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsertDelivery(item: DeliveryEntity)
    @Delete suspend fun deleteDelivery(item: DeliveryEntity)

    // Subcontractors
    @Query("SELECT * FROM subcontractors ORDER BY id DESC") fun getSubcontractors(): Flow<List<SubcontractorEntity>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsertSubcontractor(item: SubcontractorEntity)
    @Delete suspend fun deleteSubcontractor(item: SubcontractorEntity)

    // Finance
    @Query("SELECT * FROM finance ORDER BY id DESC") fun getFinance(): Flow<List<FinanceEntity>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsertFinance(item: FinanceEntity)
    @Delete suspend fun deleteFinance(item: FinanceEntity)

    // Meetings
    @Query("SELECT * FROM meetings ORDER BY date DESC") fun getMeetings(): Flow<List<MeetingEntity>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsertMeeting(item: MeetingEntity)
    @Delete suspend fun deleteMeeting(item: MeetingEntity)

    // Location
    @Query("SELECT * FROM location_logs ORDER BY id DESC") fun getLocations(): Flow<List<LocationEntity>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertLocation(item: LocationEntity)
    @Delete suspend fun deleteLocation(item: LocationEntity)
}
