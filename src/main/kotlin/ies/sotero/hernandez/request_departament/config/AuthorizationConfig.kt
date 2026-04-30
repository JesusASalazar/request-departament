package ies.sotero.hernandez.request_departament.config

import ies.sotero.hernandez.request_departament.shared.Role
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.access.expression.method.DefaultMethodSecurityExpressionHandler
import org.springframework.security.access.expression.method.MethodSecurityExpressionHandler
import org.springframework.security.access.hierarchicalroles.RoleHierarchy
import org.springframework.security.access.hierarchicalroles.RoleHierarchyImpl
import kotlin.apply

@Configuration
class AuthorizationConfig {

    @Bean
    fun roleHierarchy(): RoleHierarchy =
        RoleHierarchyImpl.fromHierarchy("${Role.ADMIN_ROLE} > ${Role.EMPLOYEE_ROLE} > ${Role.CUSTOMER_ROLE}")

    @Bean
    fun methodSecurityExpressionHandler(
        roleHierarchy: RoleHierarchy
    ): MethodSecurityExpressionHandler =
        DefaultMethodSecurityExpressionHandler().apply {
            setRoleHierarchy(roleHierarchy)
        }
}