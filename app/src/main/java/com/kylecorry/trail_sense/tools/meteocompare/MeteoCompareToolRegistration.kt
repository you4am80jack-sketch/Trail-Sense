package com.kylecorry.trail_sense.tools.meteocompare

import android.content.Context
import com.kylecorry.trail_sense.R
import com.kylecorry.trail_sense.tools.tools.infrastructure.Tool
import com.kylecorry.trail_sense.tools.tools.infrastructure.ToolCategory
import com.kylecorry.trail_sense.tools.tools.infrastructure.ToolRegistration
import com.kylecorry.trail_sense.tools.tools.infrastructure.Tools

object MeteoCompareToolRegistration : ToolRegistration {
    override fun getTool(context: Context): Tool {
        return Tool(
            Tools.METEOCOMPARE,
            context.getString(R.string.tool_meteocompare_title),
            R.drawable.ic_weather,
            R.id.meteocompareFragment,
            ToolCategory.Other,
            statusBarExtendedNavigationIds = listOf(R.id.meteocompareFragment)
        )
    }
}
