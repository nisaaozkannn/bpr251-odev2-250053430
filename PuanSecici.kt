package com.hayriyenisaozkan.kitapligimcompose.bilesenler

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hayriyenisaozkan.kitapligimcompose.R

@Composable
fun PuanSecici(
    seciliPuan: Int?,
    etkin: Boolean,
    onPuanSecildi: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        val puanlar = listOf(1, 2, 3, 4, 5)
        for (puan in puanlar) {
            val seciliMi = seciliPuan == puan
            if (seciliMi) {
                Button(
                    onClick = { onPuanSecildi(puan) },
                    enabled = etkin,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = stringResource(R.string.puan_etiketi, puan))
                }
            } else {
                OutlinedButton(
                    onClick = { onPuanSecildi(puan) },
                    enabled = etkin,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = stringResource(R.string.puan_etiketi, puan))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PuanSeciciOnizleme() {
    MaterialTheme {
        PuanSecici(
            seciliPuan = 4,
            etkin = true,
            onPuanSecildi = {}
        )
    }
}
