package ies.sotero.hernandez.request_departament.shared

enum class Role {
    ADMIN,
    EMPLOYEE;

    companion object {
        const val ADMIN_ROLE    = "ADMIN"
        const val EMPLOYEE_ROLE = "EMPLOYEE"
        const val CUSTOMER_ROLE = "CUSTOMER"  // implícito: CustomerEntity, no en el enum
    }
}
