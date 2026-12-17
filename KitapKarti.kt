package com.hayriyenisaozkan.kitapligimcompose.bilesenler

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hayriyenisaozkan.kitapligimcompose.Kitap
import com.hayriyenisaozkan.kitapligimcompose.R

@Composable
fun KitapKarti(
    kitap: Kitap,
    onTikla: () -> Unit,
    modifier: Modifier = Modifier
) {
    val yuzde = if (kitap.sayfaSayisi > 0) {
        kitap.okunanSayfa * 100 / kitap.sayfaSayisi
    } else {
        0
    }

    Card(
        onClick = onTikla,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = kitap.ad,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = kitap.tur,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = kitap.yazar,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (kitap.okunanSayfa == 0) {
                    Text(
                        text = stringResource(R.string.henuz_baslanmadi),
                        style = MaterialTheme.typography.bodySmall
                    )
                } else if (kitap.okunanSayfa == kitap.sayfaSayisi) {
                    Text(
                        text = stringResource(R.string.okundu),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                } else {
                    Text(
                        text = stringResource(
                            R.string.sayfa_durumu,
                            kitap.okunanSayfa,
                            kitap.sayfaSayisi,
                            yuzde
                        ),
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                val puanDegeri = kitap.puan
                if (puanDegeri != null && puanDegeri > 0) {
                    Text(
                        text = "\u2605".repeat(puanDegeri),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun KitapKartiOnizleme() {
    MaterialTheme {
        KitapKarti(
            kitap = Kitap(
                id = 1,
                ad = "Kucuk Prens",
                yazar = "Antoine de Saint-Exupery",
                tur = "Roman",
                sayfaSayisi = 120,
                okunanSayfa = 60,
                puan = 4
            ),
            onTikla = {}
        )
    }
}
