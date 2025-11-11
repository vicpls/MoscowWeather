package com.rs.moscowweather.ui.main.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rs.moscowweather.R
import com.rs.moscowweather.util.StringValue
import com.rs.moscowweather.util.toStringValue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WhAlertDialog(message: StringValue, retryAction: ()->Unit, dismissAction: ()->Unit){

    BasicAlertDialog(
        onDismissRequest = { dismissAction() }
    ) {
        Surface(
            modifier = Modifier.widthIn(max = 300.dp).wrapContentHeight(),
            shape = MaterialTheme.shapes.large)
        {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(message.asString(), textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(
                        onClick = dismissAction

                    ) {
                        Text(text = stringResource(R.string.dismiss))
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    TextButton(
                        onClick = {
                            retryAction()
                        }
                    ) {
                        Text(text = stringResource(R.string.retry))
                    }
                }
            }
        }
    }

}

@Preview
@Composable
fun WhAlertDialogPreview() =
    WhAlertDialog(
        "Alert text for some situation".toStringValue(),
        {},
        {}
    )