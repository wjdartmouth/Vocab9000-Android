package com.jianwang.vocab9000.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.jianwang.vocab9000.R
import com.jianwang.vocab9000.data.repository.StatsService

@Composable
fun localizedDeckTitle(title: String): String =
    if (StatsService.isStarterDeckTitle(title)) stringResource(R.string.deck_starter) else title
