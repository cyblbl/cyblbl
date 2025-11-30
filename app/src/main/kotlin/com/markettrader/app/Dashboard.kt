package com.markettrader.app

class Dashboard {

    fun display(totalRevenue: Double, productsSold: Int, topSellingProducts: List<String>, trendingCategories: List<String>) {
        println("\n--- Trader's Dashboard ---")
        println("Total Revenue: $${"%.2f".format(totalRevenue)}")
        println("Products Sold: $productsSold")
        println("\nTop Selling Products:")
        topSellingProducts.forEach { println("- $it") }
        println("\nTrending Categories:")
        trendingCategories.forEach { println("- $it") }
        println("--------------------------")
    }
}
