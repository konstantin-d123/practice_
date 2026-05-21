package ci.nsu.mobile.main.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.setupActionBarWithNavController
import ci.nsu.mobile.main.R

class MainActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val navContoller = findNavController(R.id.nav_host_fragment)
        setupActionBarWithNavController(navContoller)
    }

    override fun onSupportNavigateUp(): Boolean {
        val navContoller = findNavController(R.id.nav_host_fragment)
        return navContoller.navigateUp() || super.onSupportNavigateUp()
    }
}