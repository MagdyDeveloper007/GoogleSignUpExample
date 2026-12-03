package mohamed.mgd.googlesignupexample

import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialException
import androidx.credentials.exceptions.GetCredentialProviderConfigurationException
import androidx.credentials.exceptions.GetCredentialUnsupportedException
import androidx.credentials.exceptions.GetCredentialInterruptedException
import androidx.credentials.exceptions.NoCredentialException

object AuthErrorMapper {

    fun getMessage(exception: GetCredentialException): String {
        return when (exception) {
            is NoCredentialException ->
                "No Google account is available. Please try another account."

            is GetCredentialProviderConfigurationException ->
                "Google Sign-In is not configured correctly."

            is GetCredentialUnsupportedException ->
                "Google Sign-In is not supported on this device."

            is GetCredentialInterruptedException ->
                "Google Sign-In was interrupted. Please try again."

            else ->
                "Unable to sign in with Google. Please try again."
        }
    }
}