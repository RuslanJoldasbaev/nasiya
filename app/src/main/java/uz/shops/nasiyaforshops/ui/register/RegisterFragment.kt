package uz.shops.nasiyaforshops.ui.register

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import org.koin.android.ext.android.inject
import uz.shops.nasiyaforshops.R
import uz.shops.nasiyaforshops.databinding.FragmentRegisterBinding
import uz.shops.nasiyaforshops.ui.login.LoginFragmentDirections
import uz.shops.nasiyaforshops.utils.LocalStorage
import uz.shops.nasiyaforshops.utils.MaskWatcher
import uz.shops.nasiyaforshops.utils.PhonePasswordValidator

class RegisterFragment : Fragment(R.layout.fragment_register) {

    private lateinit var binding: FragmentRegisterBinding

    private val localStorage: LocalStorage by inject()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentRegisterBinding.bind(view)

        setupListeners()

    }

    private fun setupListeners() {
        with(binding) {
            etPhone.addTextChangedListener(MaskWatcher.phoneNumber())

            icBack.setOnClickListener {
                findNavController().popBackStack()
            }

            btnSignUp.setOnClickListener {
                val name = etName.text.toString()
                val phone = etPhone.text.toString().filter { it.isDigit() }
                val password = etPassword.text.toString()


                if (PhonePasswordValidator(phone, password).isValid()) {
                    findNavController().popBackStack()
                } else {

                    if (PhonePasswordValidator(phone, password).isNotValidPhone()) etPhone.error =
                        getString(R.string.input_phone_number)

                    if (PhonePasswordValidator(
                            phone, password
                        ).isNotValidPassword()
                    ) etPassword.error = getString(R.string.input_password)

                    if (PhonePasswordValidator(
                            phone, password
                        ).isNotValidPasswordLength()
                    ) etPassword.error = getString(R.string.password_at_least_8_symbol)

                    if (PhonePasswordValidator(
                            phone, password
                        ).isNotValidPasswordLengthLimit()
                    ) etPassword.error = getString(R.string.password_max_20)

                }
            }
        }

    }
}