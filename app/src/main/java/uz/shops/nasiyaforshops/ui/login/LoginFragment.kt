package uz.shops.nasiyaforshops.ui.login

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import org.koin.android.ext.android.inject
import uz.shops.nasiyaforshops.R
import uz.shops.nasiyaforshops.databinding.FragmentLoginBinding
import uz.shops.nasiyaforshops.utils.LocalStorage
import uz.shops.nasiyaforshops.utils.MaskWatcher
import uz.shops.nasiyaforshops.utils.PhonePasswordValidator
import uz.shops.nasiyaforshops.utils.toastMessage

class LoginFragment : Fragment(R.layout.fragment_login) {

    private lateinit var binding: FragmentLoginBinding

    private val localStorage: LocalStorage by inject()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentLoginBinding.bind(view)

        setupListeners()

    }

    private fun setupListeners() {
        with(binding) {
            etPhone.addTextChangedListener(MaskWatcher.phoneNumber())

            tvSignUp.setOnClickListener {
                findNavController().navigate(
                    LoginFragmentDirections.actionLoginFragmentToRegisterFragment()
                )
            }

            btnSignIn.setOnClickListener {
                val phone = etPhone.text.toString().filter { it.isDigit() }
                val password = etPassword.text.toString()


                if (PhonePasswordValidator(phone, password).isValid()) {
                    if ("+998$phone" == "+998997770000" && password == "password") {
                        findNavController().navigate(LoginFragmentDirections.actionLoginFragmentToSecurityFragment())
                        localStorage.isLogin = true
                    } else {
                        toastMessage("Belgisiz xatolik")
                    }
                } else {

                    if (PhonePasswordValidator(phone, password).isNotValidPhone()) etPhone.error =
                        getString(R.string.input_phone_number)

                    if (PhonePasswordValidator(
                            phone,
                            password
                        ).isNotValidPassword()
                    ) etPassword.error = getString(R.string.input_password)

                    if (PhonePasswordValidator(
                            phone,
                            password
                        ).isNotValidPasswordLength()
                    ) etPassword.error = getString(R.string.password_at_least_8_symbol)

                    if (PhonePasswordValidator(
                            phone,
                            password
                        ).isNotValidPasswordLengthLimit()
                    ) etPassword.error = getString(R.string.password_max_20)

                }
            }
        }

    }

    private fun setupObservers() {

    }
}