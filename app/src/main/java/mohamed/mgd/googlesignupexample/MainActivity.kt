package mohamed.mgd.googlesignupexample

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialException
import androidx.lifecycle.lifecycleScope
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import kotlinx.coroutines.launch
import mohamed.mgd.googlesignupexample.ui.GoogleButton
import mohamed.mgd.googlesignupexample.ui.theme.GoogleSignUpExampleTheme
import kotlin.coroutines.cancellation.CancellationException

private const val TAG = "GoogleSignUp"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            GoogleSignUpExampleTheme {
                val snackBarHostState = remember {
                    SnackbarHostState()
                }

                val context = LocalContext.current

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    snackbarHost = {
                        SnackbarHost(
                            hostState = snackBarHostState
                        )
                    }
                ) { innerPadding ->

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        GoogleButton(
                            text = stringResource(R.string.sign_up_with_google),
                            onClick = {
                                signUpWithGoogle(
                                    context = context,
                                    snackBarHostState = snackBarHostState
                                )
                            }
                        )
                    }
                }
            }
        }
    }

    private fun signUpWithGoogle(
        context: Context,
        snackBarHostState: SnackbarHostState
    ) {
        val credentialManager = CredentialManager.create(context)

        // Replace with your Web Client ID from Google Cloud Console.
        val webClientId =
            "YOUR_WEB_CLIENT_ID.apps.googleusercontent.com"

        val googleIdOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false)
            .setServerClientId(webClientId)
            .setAutoSelectEnabled(false)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        lifecycleScope.launch {
            try {
                val result = credentialManager.getCredential(
                    request = request,
                    context = context
                )

                val credential = result.credential

                if (
                    credential is CustomCredential &&
                    credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
                ) {
                    val googleIdTokenCredential =
                        GoogleIdTokenCredential.createFrom(credential.data)

                    val idToken = googleIdTokenCredential.idToken

                    if (idToken.isBlank()) {
                        snackBarHostState.showSnackbar(
                            message = "Unable to retrieve Google credentials. Please try again."
                        )
                        return@launch
                    }

                    Log.d(TAG, "Google ID token retrieved successfully.")

                } else {
                    snackBarHostState.showSnackbar(
                        message = "Unexpected Google credential received. Please try again."
                    )
                }

            } catch (e: GetCredentialCancellationException) {
                // User canceled the account picker.
                // This is an expected action, not an error.

            } catch (e: CancellationException) {
                // Preserve coroutine cancellation.
                snackBarHostState.showSnackbar(
                    message = "Something went wrong. Please try again."
                )
                throw e

            } catch (e: GetCredentialException) {
                snackBarHostState.showSnackbar(
                    message = AuthErrorMapper.getMessage(e)
                )

            } catch (e: Exception) {
                snackBarHostState.showSnackbar(
                    message = "Something went wrong. Please try again."
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GoogleButtonPreview() {
    GoogleSignUpExampleTheme {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            GoogleButton(
                text = stringResource(R.string.sign_up_with_google)
            )
        }
    }
}