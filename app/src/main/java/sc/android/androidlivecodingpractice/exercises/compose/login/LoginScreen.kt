package sc.android.androidlivecodingpractice.exercises.compose.login

import android.R.attr.button
import android.R.attr.label
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation.Companion.keyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import sc.android.androidlivecodingpractice.ui.theme.Typography

@Composable
fun LoginScreen(
    modifier: Modifier
){
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }


    Column(
        modifier= Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        //1. Welcome heading and subtitle.

        Text(
            text="Welcome Back!",
            fontWeight = FontWeight.Medium,
            style= MaterialTheme.typography.headlineMedium
        )

        Text(
            text="Sign in to continue",
            //fontWeight = FontWeight.SemiBold,
            style= MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(45.dp))

        //2. Email field.

        OutlinedTextField(
            value=email,
            onValueChange = {
                email=it
            },
            label = {
                Text(
                    text="Email"
                )
            },
            placeholder = {
                Text(
                    text="Enter your email"
                )
            },
            shape = RoundedCornerShape(10.dp)
        )

        Spacer(Modifier.height(15.dp))

        Column(){
            //3. Password field.

            OutlinedTextField(
                value = password,
                onValueChange = {
                    password=it
                },
                label = {
                    Text(
                        text = "Password"
                    )
                },
                placeholder = {
                    Text(
                        text = "Enter your password"
                    )
                },
                shape = RoundedCornerShape(10.dp)
            )

            //4. Forgot password button

            TextButton(
                onClick = {},
                modifier = Modifier.align(Alignment.End),
                contentPadding = PaddingValues.Zero
            ) {
                Text(
                    text = "Forgot Password?"
                )
            }
        }

        Spacer(Modifier.height(10.dp))

        //5. Login Button

        Button(
            onClick = {},
            modifier= Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Text(
                text="Login",
                fontSize = 20.sp
            )
        }

    }
}