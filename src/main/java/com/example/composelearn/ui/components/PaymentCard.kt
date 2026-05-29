package com.example.composelearn.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composelearn.ui.theme.ComposeLearnTheme

@Composable
fun PaymentCard(
    cardType: String,
    days: String,
    price: String,
    isSelected: Boolean = false,
    onRadioClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 2.dp,
                color = Color(0xFF898989),
                shape = RoundedCornerShape(13.dp)
            )
            .padding(8.dp)
            .clickable(onClick = onRadioClick)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = cardType, modifier = Modifier
                    .wrapContentSize()
                    .padding(7.dp), fontSize = 28.sp
            )

            RadioButton(
                selected = isSelected,
                onClick = onRadioClick,
                colors = RadioButtonDefaults.colors(
                    selectedColor = Color(0xFF9CCFFF),
                    unselectedColor = Color(0xFF000000),
                    disabledSelectedColor = Color.Green
                ),
                modifier = Modifier.scale(1.5f)
            )
        }

        Spacer(Modifier.height(5.dp))

        Text(
            text = days,
            modifier = Modifier
                .wrapContentSize()
                .padding(7.dp),
            fontSize = 26.sp,
            color = Color(0xFF757575)
        )

        Spacer(Modifier.height(5.dp))

        Text(
            text = price,
            modifier = Modifier
                .wrapContentSize()
                .padding(7.dp),
            fontSize = 23.sp,
            color = Color(0xFF262626)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PaymentCardPreview() {
    ComposeLearnTheme {
        PaymentCard(
            cardType = "Visa",
            days = "4-15 business days",
            price = "$105",
            isSelected = true,
            onRadioClick = {}
        )
    }
}
