
package com.example.kotlintestapp

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val loginInput = view.findViewById<EditText>(R.id.edit_login)
        val passwordInput = view.findViewById<EditText>(R.id.edit_password)
        val loginButton = view.findViewById<Button>(R.id.btn_login)

        val preferences = requireActivity().getSharedPreferences(
            "UserData",
            Context.MODE_PRIVATE
        )

        loginInput.setText(preferences.getString("login", ""))
        passwordInput.setText(preferences.getString("password", ""))

        loginButton.setOnClickListener {
            val login = loginInput.text.toString().trim()
            val password = passwordInput.text.toString()

            if (login.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                    requireContext(),
                    "Заполните логин и пароль",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                preferences.edit()
                    .putString("login", login)
                    .putString("password", password)
                    .apply()

                findNavController().navigate(
                    R.id.action_loginFragment_to_testFragment
                )
            }
        }
    }
}
