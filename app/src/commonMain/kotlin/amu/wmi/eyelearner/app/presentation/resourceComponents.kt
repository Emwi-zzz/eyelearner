package amu.wmi.eyelearner.app.presentation

import amu.wmi.eyelearner.app.presentation.theme.LocalThemeManager
import amu.wmi.eyelearner.app.presentation.theme.ThemeColor
import amu.wmi.eyelearner.common.GetFromJson
import amu.wmi.eyelearner.common.Resourcable
import amu.wmi.eyelearner.common.Resource
import amu.wmi.eyelearner.common.Resource.ClickType
import amu.wmi.eyelearner.common.ResourceType
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun GenerateResources(resources: List<Resource>, onIntent: (ResourceIntent) -> Unit){
    Column() {
        for (resource in resources)
            GenerateResource(resource, onIntent)
    }
}

    @Composable
    fun GenerateResource(resource: Resource, onIntent: (ResourceIntent) -> Unit) {


        when (resource.type) {
            ResourceType.TITLE        -> GenerateTitle(resource)
            ResourceType.HEADER       -> GenerateHeader(resource)
            ResourceType.TEXT         -> GenerateText(resource)
            ResourceType.INPUT_FIELD  -> GenerateInputField(resource, onIntent)
            ResourceType.BUTTON       -> GenerateButton(resource, onIntent)
            ResourceType.RESOURCES    -> GenerateResources(resource, onIntent)
            ResourceType.BOX          -> GenerateBox(resource)
            ResourceType.SPACER       -> GenerateSpacer(resource)
            ResourceType.MINI_GAME_A  -> GenerateMiniGame(resource)

            else            -> {
                Text(
                    text = "Unsupported type ",
                    modifier = Modifier.padding(top = 30.dp),
                    style = LocalThemeManager.current.getTextFont(
                        color = LocalThemeManager.current.getColor(ThemeColor.CREATURE_BODY),
                    )
                )
            }
        }
    }


        @Composable private fun GenerateTitle(resource: Resource) {
            val res: Resource.Title = GetFromJson(resource)

            Text(
                text = res.text,
                modifier = Modifier.fillMaxWidth(),
                textAlign = res.horizontalAlligment.toTextAlign(),
                style = LocalThemeManager.current.getTitleFont(
                    color = LocalThemeManager.current.getColor(res.textColor),
                    fontSize = res.textSize.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }

        @Composable private fun GenerateHeader(resource: Resource) {
            val res: Resource.Header = GetFromJson(resource)

            Text(
                text = res.text,
                modifier = Modifier.fillMaxWidth(),
                textAlign = res.horizontalAlligment.toTextAlign(),
                style = LocalThemeManager.current.getTitleFont(
                    color = LocalThemeManager.current.getColor(res.textColor),
                    fontSize = res.textSize.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }

        @Composable private fun GenerateText(resource: Resource) {
            val res: Resource.Text = GetFromJson(resource)

            Text(
                text = res.text,
                modifier = Modifier.fillMaxWidth(),
                textAlign = res.horizontalAlligment.toTextAlign(),
                style = LocalThemeManager.current.getTextFont(
                    color = LocalThemeManager.current.getColor(res.textColor),
                    fontSize = res.textSize.sp
                )
            )
        }

@Composable
private fun GenerateInputField(resource: Resource, onIntent: (ResourceIntent) -> Unit) {
    val res: Resource.InputField = GetFromJson(resource)
    val themeManager = LocalThemeManager.current

    var text by remember(resource.id) { mutableStateOf("") }

    OutlinedTextField(
        value = text,
        onValueChange = { newText ->
            text = newText
            onIntent(ResourceIntent.Interaction(resource.id, ClickType.SAVE_CHANGES, newText))
        },
        placeholder = {
            Text(
                text = res.placeHolderText,
                style = themeManager.getTextFont(
                    color = themeManager.getColor(res.textColor),
                ),
            )
        },
        textStyle = themeManager.getTitleFont(
            color = themeManager.getColor(res.textColor),
        ),
        modifier = Modifier.fillMaxWidth(),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = themeManager.getColor(ThemeColor.INTERACTIBLE_PANEL),
            unfocusedBorderColor = themeManager.getColor(ThemeColor.SECONDARY_PANEL),
            focusedLabelColor = themeManager.getColor(ThemeColor.TEXT),
            unfocusedLabelColor = themeManager.getColor(ThemeColor.SECONDARY_TEXT),
            cursorColor = themeManager.getColor(ThemeColor.MAIN_TEXT),
            focusedContainerColor = themeManager.getColor(ThemeColor.MAIN_PANEL),
            unfocusedContainerColor = themeManager.getColor(ThemeColor.MAIN_PANEL),
        ),
    )
}

        @Composable private fun GenerateButton(resource: Resource, onIntent: (ResourceIntent) -> Unit) {
            val res: Resource.Button = GetFromJson(resource)

            Button(
                onClick = { onIntent(ResourceIntent.Interaction(resource.id, res.buttonData.clickableType, res.buttonData.value)) },
                modifier = Modifier.fillMaxWidth().padding(top = 20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = LocalThemeManager.current.getColor(res.buttonColor),
                    contentColor = LocalThemeManager.current.getColor(res.textColor)
                )
            ) {
                Text(
                    text = res.buttonText,
                    style = LocalThemeManager.current.getTitleFont(fontSize = res.textSize.sp)
                )
            }
        }

        @Composable private fun GenerateResources(resource: Resource, onIntent: (ResourceIntent) -> Unit) {
            val res: Resource.Resources = GetFromJson(resource)

            if (!res.putInsideCard) {
                res.resources.forEach { GenerateResource(it, onIntent) }
                return
            }

            val theme = LocalThemeManager.current
            val isClickable = res.isButton

            val baseColor = if (res.useCustomColor) {
                res.customColor.toComposeColor()
            } else if (isClickable) {
                theme.getColor(ThemeColor.SECONDARY_PANEL)
            } else {
                theme.getColor(res.cardColor)
            }

            val interactionSource = remember { MutableInteractionSource() }
            val hovered by interactionSource.collectIsHoveredAsState()
            val containerColor = if (isClickable && hovered) baseColor.lighten(0.05f) else baseColor

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .then(
                        if (isClickable) {
                            Modifier.clickable(
                                interactionSource = interactionSource,
                                indication = null,
                                onClick = {
                                    onIntent(ResourceIntent.Interaction(resource.id, res.buttonData.clickableType, res.buttonData.value))
                                }
                            )
                        } else {
                            Modifier
                        }
                    ),
                shape = RoundedCornerShape(if (isClickable) 12.dp else 20.dp),
                colors = CardDefaults.cardColors(containerColor = containerColor)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(0.dp, Alignment.Top)
                ) {
                    res.resources.forEach { GenerateResource(it, onIntent) }
                }
            }
        }

        @Composable private fun GenerateBox(resource: Resource) {
            val res: Resource.Box = GetFromJson(resource)

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(res.height.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(res.color.toComposeColor())
            )
        }

        @Composable private fun GenerateSpacer(resource: Resource) {
            val res: Resource.Spacer = GetFromJson(resource)

            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(res.height.dp)
            )
        }

        @Composable private fun GenerateMiniGame(resource: Resource) {
            val res: Resource.MiniGame = GetFromJson(resource)

            var playerX by remember { mutableStateOf(res.startX.coerceIn(0, res.gridWidth - 1)) }
            var playerY by remember { mutableStateOf(res.startY.coerceIn(0, res.gridHeight - 1)) }

            val reachedGoal = playerX == res.goalX && playerY == res.goalY

            fun move(dx: Int, dy: Int) {
                playerX = (playerX + dx).coerceIn(0, res.gridWidth - 1)
                playerY = (playerY + dy).coerceIn(0, res.gridHeight - 1)
            }

            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(res.gridColor.toComposeColor())
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // --- Grid (left) ---
                    Column(
                        verticalArrangement = Arrangement.spacedBy(res.cellGap.dp)
                    ) {
                        for (y in 0 until res.gridHeight) {
                            Row(horizontalArrangement = Arrangement.spacedBy(res.cellGap.dp)) {
                                for (x in 0 until res.gridWidth) {
                                    val isPlayer = x == playerX && y == playerY
                                    val isGoal = x == res.goalX && y == res.goalY

                                    val color = when {
                                        isPlayer -> res.playerColor
                                        isGoal -> res.goalColor
                                        else -> res.cellColor
                                    }

                                    Box(
                                        modifier = Modifier
                                            .size(res.cellSize.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(color.toComposeColor())
                                    )
                                }
                            }
                        }
                    }

                    // --- Controls (right) ---
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (reachedGoal) "Goal!" else "Move",
                            style = LocalThemeManager.current.getTextFont(
                                color = LocalThemeManager.current.getColor(ThemeColor.SECONDARY_TEXT),
                                fontSize = 13.sp
                            )
                        )
                        ArrowButton("▲") { move(0, -1) }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ArrowButton("◀") { move(-1, 0) }
                            ArrowButton("▶") { move(1, 0) }
                        }
                        ArrowButton("▼") { move(0, 1) }
                    }
                }
            }

        }

        @Composable private fun ArrowButton(symbol: String, onClick: () -> Unit) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(LocalThemeManager.current.getColor(ThemeColor.MAIN_PANEL))
                    .clickable(onClick = onClick),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = symbol,
                    style = LocalThemeManager.current.getTitleFont(
                        color = LocalThemeManager.current.getColor(ThemeColor.MAIN_TEXT),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }


//Helpers
private fun Resource.HorizontalAlligment.toTextAlign(): TextAlign = when (this) {
    Resource.HorizontalAlligment.START -> TextAlign.Start
    Resource.HorizontalAlligment.CENTER -> TextAlign.Center
    Resource.HorizontalAlligment.END -> TextAlign.End
}









