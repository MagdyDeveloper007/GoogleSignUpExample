package mohamed.mgd.googlesignupexample.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mohamed.mgd.googlesignupexample.R
import mohamed.mgd.googlesignupexample.ui.theme.Shapes

@Composable
fun GoogleButton(
    text: String,
    modifier: Modifier = Modifier,
    loadingText: String = stringResource(R.string.creating_account),
    icon: Painter = painterResource(R.drawable.ic_google_logo),
    shape: Shape = Shapes.medium,
    border: BorderStroke = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.secondary),
    color: Color = MaterialTheme.colorScheme.surface,
    progressIndicatorColor: Color = MaterialTheme.colorScheme.primary,
    onClick: (() -> Unit)? = null
) {
    var clicked by remember { mutableStateOf(false) }
    Surface(
        modifier = modifier,
        onClick = {
            clicked = !clicked
            onClick?.invoke()
        },
        enabled = !clicked,
        shape = shape,
        border = border,
        color = color
    ) {
        Row(
            modifier = Modifier
                .padding(start = 12.dp, end = 12.dp)
                .animateContentSize(
                    animationSpec = tween(
                        durationMillis = 300,
                        easing = LinearOutSlowInEasing
                    )
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                modifier = Modifier.padding(top = 12.dp, bottom = 12.dp),
                painter = icon,
                contentDescription = "Google Button",
                tint = Color.Unspecified
            )
            Text(
                text = if (!clicked) text else loadingText
            )

            if (clicked) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .height(16.dp)
                        .width(16.dp),
                    strokeWidth = 2.dp,
                    color = progressIndicatorColor
                )
            }
        }
    }
}


@Preview
@Composable
fun GoogleButtonPreview() {
    GoogleButton(stringResource(R.string.sign_up_with_google))

}