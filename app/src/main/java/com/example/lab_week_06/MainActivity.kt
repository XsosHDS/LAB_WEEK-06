package com.example.lab_week_06

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab_week_06.model.CatBreed
import com.example.lab_week_06.model.CatModel
import com.example.lab_week_06.model.Gender

class MainActivity : AppCompatActivity() {
    private val recyclerView: RecyclerView by lazy {
        findViewById(R.id.recycler_view)
    }
    private val catAdapter by lazy {
//Glide is used here to load the images
        CatAdapter(layoutInflater, GlideImageLoader(this), object:
        CatAdapter.OnClickListener{
            override fun onItemClick(cat: CatModel) = showSelectionDialog(cat)
        })
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
//Setup the adapter for the recycler view
        recyclerView.adapter = catAdapter
//Setup the layout manager for the recycler view
//A layout manager is used to set the structure of the item views
//For this tutorial, we're using the vertical linear structure
        recyclerView.layoutManager = LinearLayoutManager(this,
            LinearLayoutManager.VERTICAL, false)
//Add data to the model list in the adapter

        //Instantiate ItemTouchHelper for the swipe to delete callback and
//attach it to the recycler view
        val itemTouchHelper = ItemTouchHelper(catAdapter.swipeToDeleteCallback)
        itemTouchHelper.attachToRecyclerView(recyclerView)

        catAdapter.setData(
            listOf(
                CatModel(
                    Gender.Male,
                    CatBreed.BalineseJavanese,
                    "Fred",
                    "Silent and deadly",
                    "https://cdn2.thecatapi.com/images/7dj.jpg"
                ),
                CatModel(
                    Gender.Female,
                    CatBreed.ExoticShorthair,
                    "Wilma",
                    "Cuddly assassin",
                    "https://cdn2.thecatapi.com/images/egv.jpg"
                ),
                CatModel(
                    Gender.Unknown,
                    CatBreed.AmericanCurl,
                    "Curious George",
                    "Award winning investigator",
                    "https://cdn2.thecatapi.com/images/bar.jpg"
                ),
                CatModel(
                    Gender.Unknown,
                    CatBreed.Abyssinian,
                    "Abys",
                    "Child prodigy",
                    "https://cdn2.thecatapi.com/images/0XYvRd7oD.jpg"

                ),
                CatModel(
                    Gender.Unknown,
                    CatBreed.Bengal,
                    "Beng",
                    "The great and powerful",
                    "https://cdn2.thecatapi.com/images/Rl39SPjDO.png"

                ),
                CatModel(
                    Gender.Unknown,
                    CatBreed.AmericanCurl,
                    "Acur",
                    "Curious and cuddly",
                    "https://cdn2.thecatapi.com/images/xnsqonbjW.jpg"
                ),
                CatModel(
                    Gender.Female,
                    CatBreed.ExoticShorthair,
                    "Esho",
                    "Sweet and peaceful",
                    "https://cdn2.thecatapi.com/images/YnPrYEmfe.jpg"

                ),
                CatModel(
                    Gender.Unknown,
                    CatBreed.Birman,
                    "Birm",
                    "The sacred one",
                    "https://cdn2.thecatapi.com/images/HOrX5gwLS.jpg"

                ),
                CatModel(
                    Gender.Male,
                    CatBreed.LongHairAbyssinian,
                    "Soma",
                    "Fox cat",
                    "https://cdn2.thecatapi.com/images/EPF2ejNS0.jpg"

                ),
                CatModel(
                    Gender.Female,
                    CatBreed.Bengal,
                    "Cher",
                    "The fastest cat",
                    "https://cdn2.thecatapi.com/images/IFXsxmXLm.jpg"


                )
            )
        )
    }

    private fun showSelectionDialog(cat: CatModel) {
        AlertDialog.Builder(this)
        //Set the title of the dialog
            .setTitle("Cat Selected")
        //Set the message of the dialog
            .setMessage("You have selected cat ${cat.name}")
        //Set if the OK button should be enabled
            .setPositiveButton("OK") { _, _ -> }.show()


    }
}