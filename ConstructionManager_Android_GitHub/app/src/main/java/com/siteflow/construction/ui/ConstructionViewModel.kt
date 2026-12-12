package com.siteflow.construction.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.siteflow.construction.data.*
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ConstructionViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDatabase.getInstance(app).dao()

    val users = dao.getUsers().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val projects = dao.getProjects().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val stock = dao.getStock().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val deliveries = dao.getDeliveries().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val subcontractors = dao.getSubcontractors().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val finance = dao.getFinance().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val meetings = dao.getMeetings().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val locations = dao.getLocations().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun adjustStock(item: StockEntity, delta: Int) = viewModelScope.launch {
        val newQty = (item.quantity + delta).coerceAtLeast(0)
        val status = when {
            newQty == 0 -> "Out of Stock"
            newQty <= 200 -> "Low Stock"
            else -> "In Stock"
        }
        dao.upsertStock(item.copy(quantity = newQty, status = status))
    }

    fun toggleDelivery(item: DeliveryEntity) = viewModelScope.launch {
        dao.upsertDelivery(item.copy(status = if (item.status == "Arrived") "Pending" else "Arrived"))
    }

    fun addProject(siteName: String, location: String, workType: String, staff: String) = viewModelScope.launch {
        val id = "P" + String.format("%03d", projects.value.size + 1)
        dao.upsertProject(ProjectEntity(id, siteName, location, workType, staff))
    }

    fun addStock(name: String, qty: Int, site: String) = viewModelScope.launch {
        val id = "M" + String.format("%03d", stock.value.size + 1)
        val status = if (qty <= 200) "Low Stock" else "In Stock"
        dao.upsertStock(StockEntity(id, name, qty, site, status))
    }

    fun addDelivery(vehicleNo: String, driver: String, supplier: String, projectId: String) = viewModelScope.launch {
        dao.upsertDelivery(DeliveryEntity(vehicleNo, driver, supplier, projectId, "Pending"))
    }
}
