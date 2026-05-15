package com.example.kaushalyakarnataka.data

import com.example.kaushalyakarnataka.model.Review
import com.example.kaushalyakarnataka.model.Service
import com.example.kaushalyakarnataka.model.Worker

object MockData {
    val workers = listOf(
        Worker("1", "Ramesh Kumar", "Electrician", "9876543210", 4.5f, "Expert in home wiring and fan repairs."),
        Worker("2", "Suresh Anna", "Plumber", "9876543211", 4.2f, "Specialist in pipe leakage and bathroom fittings."),
        Worker("3", "Manju Nath", "Carpenter", "9876543212", 4.8f, "Quality furniture maker and repairer.")
    )

    val services = listOf(
        Service("s1", "Fan Repair", "200", "Electrician", "Complete fan motor winding and repair.", "1"),
        Service("s2", "New Connection", "500", "Electrician", "Installing new electrical points.", "1"),
        Service("s3", "Tap Leakage", "150", "Plumber", "Fixing minor tap leaks.", "2")
    )

    val reviews = listOf(
        Review("r1", "1", "Ganesh", "Excellent work, very punctual.", 5),
        Review("r2", "1", "Deepa", "Good service but arrived a bit late.", 4)
    )
}
