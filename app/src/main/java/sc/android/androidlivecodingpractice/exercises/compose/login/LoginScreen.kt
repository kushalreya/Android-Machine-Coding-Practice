package sc.android.androidlivecodingpractice.exercises.compose.login

import android.R.attr.password
import android.util.Patterns
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

@Composable
fun LoginScreen(
    modifier: Modifier
){
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisibility by remember { mutableStateOf(false) }

    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    var isLoading by remember { mutableStateOf(false) }

    val focusController = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()

    fun validateForm(): Boolean{
        if(email.isBlank()){
            emailError="Please enter your email"
        }else if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
            emailError="Please enter a valid email"
        }else{
            emailError=null
        }

        if(password.isBlank()){
            passwordError="Please enter your password"
        }else if(password.length<8){
            passwordError="password length should minimum 8."
        }else{
            passwordError=null
        }

        return (emailError==null && passwordError==null)
    }

    fun login(){
        if(isLoading|| !validateForm()){
            return
        }
        focusController.clearFocus()
        keyboardController?.hide()

        isLoading=true

        coroutineScope.launch{
            try{
                delay(2.seconds)
            }finally {
                isLoading=false
            }
        }
    }

    //parent column

    Column(
        modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(scrollState)
            .clickable {
                focusController.clearFocus()
                keyboardController?.hide()
            }
            .padding(40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        //welcome text column
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Welcome Back!",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineLarge
            )

            Text(
                text = "Sign in to continue",
                style = MaterialTheme.typography.titleLarge
            )
        }

        //text field column
        Column(
            modifier = Modifier.padding(top = 50.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ){

            //email text box
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = email,
                onValueChange = {
                    email = it
                    emailError=null
                },
                label = {
                    Text(
                        text = "Email"
                    )
                },
                shape = RoundedCornerShape(10.dp),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                ),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = "email"
                    )
                },
                isError = emailError!=null,
                supportingText = {
                    emailError?.let {error->
                        Text(
                            text = error
                        )
                    }
                }
            )

            //password text box
            Column(
                verticalArrangement = Arrangement.Center,
            ) {
                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = password,
                    onValueChange = {
                        password = it
                        passwordError=null
                    },
                    label = {
                        Text(
                            text = "Password"
                        )
                    },
                    shape = RoundedCornerShape(10.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done
                    ),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Key,
                            contentDescription="password"
                        )
                    },
                    trailingIcon = {
                        IconButton(
                            onClick = {
                                passwordVisibility=!passwordVisibility
                            }
                        ) {
                            Icon(
                                imageVector =
                                    if(!passwordVisibility){
                                        Icons.Default.Visibility
                                    }else{
                                        Icons.Default.VisibilityOff
                                    }
                                ,
                                contentDescription=
                                    if(!passwordVisibility){
                                        "Password not visible"
                                    }else{
                                        "Password visible"
                                    }

                            )
                        }
                    },
                    visualTransformation =
                        if(passwordVisibility){
                            //norm text
                            VisualTransformation.None
                        }else{
                            //bullet text
                            PasswordVisualTransformation('•')
                        }
                    ,
                    isError = passwordError!=null,
                    supportingText = {
                        passwordError?.let { error->
                            Text(
                                text = error
                            )

                        }
                    }
                )

                TextButton(
                    onClick = {
                        focusController.clearFocus()
                        keyboardController?.hide()
                    },
                    modifier = Modifier.align(Alignment.End),
                    contentPadding = PaddingValues.Zero
                ) {
                    Text(
                        text = "Forgot Password?",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodyLarge,
                        textDecoration = TextDecoration.Underline
                    )
                }
            }
        }

        //sign in button
        Button(
            onClick = {
                login()
            },
            modifier = Modifier
                .padding(top = 25.dp)
                .fillMaxWidth(),
            enabled = !isLoading
        ) {
            if(isLoading){
                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    strokeCap = StrokeCap.Round,
                    strokeWidth = 4.dp,
                    gapSize = 4.dp,
                    trackColor = MaterialTheme.colorScheme.primary,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
            else{
                Text(
                    modifier = Modifier.width(250.dp),
                    text = "Sign in",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
            }
        }

        //login button
        Row(
            modifier = Modifier.padding(top = 13.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Already have an account?",
                fontWeight = FontWeight.Bold
            )

            TextButton(
                onClick = {
                    focusController.clearFocus()
                    keyboardController?.hide()
                },
                contentPadding = PaddingValues.Zero
            ) {
                Text(
                    text = "Login",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyLarge,
                    textDecoration = TextDecoration.Underline
                )
            }
        }
    }
}