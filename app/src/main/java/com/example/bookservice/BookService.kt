package com.example.bookservice

import android.app.Service
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.util.Log
import kotlin.random.Random

class BookService : Service()
{
    private val handler = Handler(Looper.getMainLooper())
    private var currentFile = 0
    private val total = 5
    private val data = mutableListOf<String>()

    private val books: Map<String, String> = mapOf(
        "Moby Dick; Or, The Whale" to """
    "Moby Dick; Or, The Whale" by Herman Melville is a novel written in the mid-19th century. The story follows Ishmael, a sailor on a whaling voyage, who seeks adventure and escape from his gloomy life on land. As he embarks on this journey, he becomes drawn into the complex world of whaling and is introduced to the ominous figure of Captain Ahab, whose obsession with a legendary white whale ultimately drives the narrative. At the start of the novel, Ishmael introduces himself and shares his philosophy about the sea as a remedy for his melancholic disposition. He muses on the magnetic pull of the ocean, describing not only his own urge to set sail but also the collective longing of city dwellers for the water. Ishmael's journey takes him to New Bedford, where he experiences a series of humorous and strange encounters while seeking lodging before joining a whaling ship. As he navigates his way through the town, he is introduced to Queequeg, a tattooed harpooner with a mysterious past, setting the stage for a unique friendship that unfolds amidst the backdrop of whaling adventures.
    """.trimIndent(),

        "Frankenstein; Or, The Modern Prometheus" to """
    "Frankenstein; Or, The Modern Prometheus" by Mary Wollstonecraft Shelley is a novel written in the early 19th century. The story explores themes of ambition, the quest for knowledge, and the consequences of man's hubris through the experiences of Victor Frankenstein and the monstrous creation of his own making. The opening of the book introduces Robert Walton, an ambitious explorer on a quest to discover new lands and knowledge in the icy regions of the Arctic. In his letters to his sister Margaret, he expresses both enthusiasm and the fear of isolation in his grand venture. As Walton's expedition progresses, he encounters a mysterious, emaciated stranger who has faced great suffering—furthering the intrigue of his narrative. This stranger ultimately reveals his tale of creation, loss, and the profound consequences of seeking knowledge that lies beyond human bounds. The narrative is set up in a manner that suggests a deep examination of the emotions and ethical dilemmas faced by those who dare to defy the natural order.
    """.trimIndent(),

        "A Christmas Carol in Prose; Being a Ghost Story of Christmas" to """
    "A Christmas Carol in Prose; Being a Ghost Story of Christmas" by Charles Dickens is a novella written in the early 19th century. The story centers around Ebenezer Scrooge, a miserly old man, who is transformed after being visited by the ghost of his deceased partner, Jacob Marley, and the spirits of Christmas Past, Present, and Yet to Come. The novella explores themes of redemption, compassion, and the true spirit of Christmas, emphasizing the importance of generosity and kindness. The opening of the story establishes Scrooge's character as cold-hearted and uncharitable, focusing heavily on his disdain for Christmas and his lack of empathy towards others. As the narrative begins, Marley's ghost visits him to warn Scrooge of the dire consequences of his selfishness, foreshadowing the transformative journey that will follow. Scrooge's interactions with his cheerful nephew and the charitable gentlemen seeking donations highlight his isolation and bitterness, setting the stage for the exploration of his past, present, and future through ghostly visitations. This initial setup creates a compelling contrast between Scrooge's grim reality and the joy of the festive season that others experience around him.
    """.trimIndent(),

        "Pride and Prejudice" to """
    "Pride and Prejudice" by Jane Austen is a classic novel written in the early 19th century. The story delves into themes of love, social class, and individual agency, largely revolving around the life of Elizabeth Bennet, one of five sisters from a modest but genteel family navigating the complex social landscape of Regency England. The opening of the novel introduces the seemingly universal truth that a single man of wealth is a target for matchmaking mothers in the neighborhood. Mrs. Bennet is eager to marry off her daughters and is excited to hear about the arrival of Mr. Bingley, a wealthy young man who has taken up residence at Netherfield Park. Mr. Bennet's teasing yet indifferent nature contrasts sharply with Mrs. Bennet's anxious and businesslike demeanor as she plans to visit Mr. Bingley to create an opportunity for her daughters. Their witty exchanges set the tone for the story's exploration of family dynamics and social expectations, while also hinting at deeper character developments and the challenges Elizabeth will face regarding love and prejudice in her interactions with Mr. Darcy and the Bingley family.
    """.trimIndent(),

        "The Strange Case of Dr. Jekyll and Mr. Hyde" to """
    "The Strange Case of Dr. Jekyll and Mr. Hyde" by Robert Louis Stevenson is a novella written during the late 19th century that delves into the duality of human nature and the struggle between good and evil. The narrative follows Mr. Utterson, a lawyer, as he investigates the mysterious relationship between his friend, Dr. Jekyll, and the sinister Mr. Hyde, uncovering dark secrets that test the boundaries of morality. At the start of the novella, we meet Mr. Utterson and his distant cousin, Mr. Enfield, who discuss a strange door that Enfield associates with a disturbing story about Hyde trampling a young girl and displaying an unsettling demeanor. Utterson becomes increasingly intrigued by Hyde, especially when he discovers that Hyde stands to inherit Jekyll's wealth upon the doctor's disappearance. The text evokes a sense of foreboding as Utterson grapples with his concerns for Jekyll's welfare while unraveling the enigma surrounding Hyde, whose appearance elicits an inexplicable sense of dread. As the tale unfolds, it sets the stage for a profound exploration of identity, shame, and the darker aspects of human behavior.
    """.trimIndent()
    )

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int
    {
        Log.d("MyService -------->", "started")
        download()
        return START_STICKY
    }
    private fun download()
    {
        currentFile = Random.nextInt(0, total)
        Log.d("MyService ----------->", "downloading file ...$currentFile")
        handler.postDelayed( {download()},1000)
        data.add(books.keys.toTypedArray()[currentFile])
        data.add((1 + books.values.toTypedArray()[currentFile].count{ c -> c == ' ' }).toString())
        data.add(books.values.toTypedArray()[currentFile].count{c -> c in 'A'..<'z' }.toString())
        data.add(books.values.toTypedArray()[currentFile].split(" ").groupingBy{it}.eachCount().maxBy{it.value}.key)
        Log.d("MyService ----------->", "END")
        val broadcastIntent = Intent("com.example.DATA_DOWNLOADED")
        broadcastIntent.putStringArrayListExtra("DATA_LIST", ArrayList(data))
        sendBroadcast(Intent(broadcastIntent))
        stopSelf()
    }
    override fun onBind(p0: Intent?): IBinder?
    {
        Log.d("MyService ----------->", "onBind()")
        return null
    }
    override fun onDestroy()
    {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
        Log.d("MyService ----------->", "onDestroy()")
    }
}