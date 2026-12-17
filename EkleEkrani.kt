package com.hayriyenisaozkan.kitapligimcompose.ekranlar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.hayriyenisaozkan.kitapligimcompose.R

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EkleEkrani(
    turler: List<String>,
    onKaydet: (String, String, String, Int) -> Unit,
    onIptal: () -> Unit,
    modifier: Modifier = Modifier
) {
    var ad by rememberSaveable { mutableStateOf("") }
    var yazar by rememberSaveable { mutableStateOf("") }
    var sayfaSayisiMetni by rememberSaveable { mutableStateOf("") }
    var seciliTur by rememberSaveable { mutableStateOf(turler.firstOrNull() ?: "Roman") }
    var sayfaHatali by rememberSaveable { mutableStateOf(false) }

    val formGecerli = ad.isNotBlank() && yazar.isNotBlank()

    Scaffold(
        modifier = modifier.fillMaxSize()
    ) { icBosluk ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(icBosluk)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.yeni_kitap_baslik),
                    style = MaterialTheme.typography.headlineSmall
                )
                OutlinedButton(onClick = onIptal) {
                    Text(text = stringResource(R.string.geri_don))
                }
            }

            OutlinedTextField(
                value = ad,
                onValueChange = { ad = it },
                singleLine = true,
                label = { Text(text = stringResource(R.string.kitap_adi_etiket)) },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = yazar,
                onValueChange = { yazar = it },
                singleLine = true,
                label = { Text(text = stringResource(R.string.yazar_etiket)) },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = sayfaSayisiMetni,
                onValueChange = {
                    sayfaSayisiMetni = it
                    sayfaHatali = false
                },
                isError = sayfaHatali,
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                label = { Text(text = stringResource(R.string.sayfa_sayisi_etiket)) },
                modifier = Modifier.fillMaxWidth()
            )

            if (sayfaHatali) {
                Text(
                    text = stringResource(R.string.hatali_toplam_sayfa),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Text(
                text = stringResource(R.string.tur_secimi_baslik),
                style = MaterialTheme.typography.titleSmall
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                for (tur in turler) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = seciliTur == tur,
                            onClick = { seciliTur = tur }
                        )
                        Text(
                            text = tur,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                enabled = formGecerli,
                onClick = {
                    val sayfa = sayfaSayisiMetni.trim().toIntOrNull()
                    if (sayfa == null || sayfa < 1 || sayfa > 5000) {
                        sayfaHatali = true
                    } else {
                        sayfaHatali = false
                        onKaydet(ad, yazar, seciliTur, sayfa)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = stringResource(R.string.kaydet))
            }
        }
    }
}
