package com.markettrader.app

// For now, we'll define a simple data class to represent sales data.
// Later, this might be replaced with a more complex model based on the Shopee API response.
data class SalesData(val category: String, val month: Int, val sales: Double)

class TrendPredictor {

    /**
     * Predicts trending categories based on historical sales data.
     * This is a simple implementation that calculates the growth rate between the last two months.
     */
    fun predict(salesData: List<SalesData>): List<String> {
        // Group sales data by category
        val salesByCategory = salesData.groupBy { it.category }

        // Calculate growth rate for each category
        val growthRates = salesByCategory.mapValues { (_, sales) ->
            val sortedSales = sales.sortedBy { it.month }
            if (sortedSales.size < 2) {
                0.0 // Not enough data to calculate growth
            } else {
                val lastMonthSales = sortedSales.last().sales
                val previousMonthSales = sortedSales[sortedSales.size - 2].sales
                if (previousMonthSales > 0) {
                    (lastMonthSales - previousMonthSales) / previousMonthSales
                } else {
                    0.0
                }
            }
        }

        // Sort categories by growth rate in descending order
        val trendingCategories = growthRates.entries.sortedByDescending { it.value }.map { it.key }

        return trendingCategories
    }
}
