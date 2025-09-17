package uz.shops.nasiyaforshops.utils

class PhonePasswordValidator(private val phone: String, private val password: String) {
    fun isValid(): Boolean {
        return phone.length == 9 && password.length > 7 && password.length <= 20
    }

    fun isNotValidPhone(): Boolean {
        return phone.length != 9
    }

    fun isNotValidPasswordLength(): Boolean {
        return password.length <= 7
    }

    fun isNotValidPassword(): Boolean {
        return password.isEmpty()
    }

    fun isNotValidPasswordLengthLimit(): Boolean {
        return password.length >= 20
    }
}