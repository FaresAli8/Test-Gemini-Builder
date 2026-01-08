package com.smartqr.app.ui.screens

import android.graphics.Bitmap
import android.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter
import com.smartqr.app.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GeneratorScreen() {
    var textState by remember { mutableStateOf("") }
    var qrBitmap by remember { mutableStateOf<Bitmap?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.hero_image),
            contentDescription = "Banner",
            modifier = Modifier.size(150.dp).padding(bottom = 16.dp)
        )
        
        Text("أنشئ كود QR الخاص بك", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = textState,
            onValueChange = { textState = it },
            label = { Text("أدخل النص أو الرابط") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (textState.isNotEmpty()) {
                    qrBitmap = generateQRCode(textState)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("توليد الكود")
        }

        Spacer(modifier = Modifier.height(24.dp))

        qrBitmap?.let { bitmap ->
            Card(elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)) {
                Image(
                    bitmap = bitmap.asImageBitmap(),
                    contentDescription = "QR Code",
                    modifier = Modifier.size(250.dp).padding(16.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { /* Share Logic */ }) {
                    Text("مشاركة")
                }
                OutlinedButton(onClick = { /* Save Logic */ }) {
                    Text("حفظ")
                }
            }
        }
    }
}

fun generateQRCode(text: String): Bitmap {
    val size = 512
    val bitMatrix = QRCodeWriter().encode(text, BarcodeFormat.QR_CODE, size, size)
    val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.RGB_565)
    for (x in 0 until size) {
        for (y in 0 until size) {
            bitmap.setPixel(x, y, if (bitMatrix.get(x, y)) Color.BLACK else Color.WHITE)
        }
    }
    return bitmap
}