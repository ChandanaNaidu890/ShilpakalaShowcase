package com.shilpakala.showcase

import java.io.Serializable

data class Sculpture(
    val id: String,
    val title: String,
    val description: String,
    val artistName: String,
    val mainImageRes: Int,
    val timelineImageRes: List<Int>
) : Serializable

object MockData {
    val sculptures = listOf(
        Sculpture(
            id = "SK-001",
            title = "Lord Ganesha in Black Stone",
            description = "A meticulously carved black stone idol of Lord Ganesha, displaying the intricate Hoysala style jewelry and a serene expression.",
            artistName = "Ramesh Shilpi",
            mainImageRes = R.drawable.sculpture_1,
            timelineImageRes = listOf(R.drawable.sculpture_2, R.drawable.sculpture_3)
        ),
        Sculpture(
            id = "SK-002",
            title = "Nandi The Divine Bull",
            description = "Traditional Nandi carved from a single block of grey granite. Features smooth curves and detailed bells around the neck.",
            artistName = "Suresh Achari",
            mainImageRes = R.drawable.sculpture_2,
            timelineImageRes = listOf(R.drawable.sculpture_1)
        ),
        Sculpture(
            id = "SK-003",
            title = "Saraswati - Goddess of Knowledge",
            description = "Exquisite wooden carving of Goddess Saraswati playing the Veena. Carved using seasoned teak wood with a natural polish.",
            artistName = "Ananda Rao",
            mainImageRes = R.drawable.sculpture_4,
            timelineImageRes = listOf()
        ),
        Sculpture(
            id = "SK-004",
            title = "Buddha in Meditation",
            description = "A peaceful Buddha statue carved in white marble, perfect for gardens or indoor meditation spaces.",
            artistName = "Keshava",
            mainImageRes = R.drawable.sculpture_5,
            timelineImageRes = listOf(R.drawable.sculpture_4)
        ),
        Sculpture(
            id = "SK-005",
            title = "Intricate Temple Pillar",
            description = "A miniature replica of a Hoysala temple pillar, demonstrating complex lathe-turned stone patterns.",
            artistName = "Ramesh Shilpi",
            mainImageRes = R.drawable.sculpture_3,
            timelineImageRes = listOf(R.drawable.sculpture_1, R.drawable.sculpture_2)
        )
    )

    private var _sculptures: List<Sculpture> = emptyList()

    init {
        val list = mutableListOf<Sculpture>()
        list.addAll(sculptures)
        
        val drawables = listOf(
            R.drawable.sculpture_1, 
            R.drawable.sculpture_2, 
            R.drawable.sculpture_3, 
            R.drawable.sculpture_4, 
            R.drawable.sculpture_5
        )
        
        for (i in 0 until 15) {
            val localImageId = drawables[i % 5]
            val timelineImageId = drawables[(i + 1) % 5]
            
            list.add(
                Sculpture(
                    id = "SK-${String.format("%03d", i + 6)}",
                    title = "Heritage Carving ${i + 6}",
                    description = "A magnificent traditional carving demonstrating the rich heritage of Shivarapatna. This piece showcases the timeless dedication of the Shilpis.",
                    artistName = listOf("Ramesh Shilpi", "Suresh Achari", "Ananda Rao", "Keshava").random(),
                    mainImageRes = localImageId,
                    timelineImageRes = listOf(timelineImageId)
                )
            )
        }
        _sculptures = list
    }

    fun getAll(): List<Sculpture> {
        return _sculptures
    }
}
