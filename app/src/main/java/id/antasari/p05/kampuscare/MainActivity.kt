
package id.antasari.p05.kampuscare

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import id.antasari.p05.kampuscare.databinding.ActivityMainBinding
import id.antasari.p05.kampuscare.ui.home.HomeFragment
import id.antasari.p05.kampuscare.ui.list.ListFragment
import id.antasari.p05.kampuscare.ui.settings.SettingsFragment
import id.antasari.p05.kampuscare.ui.detail.DetailFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d("KampusCare", "MainActivity onCreate")

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            tampilkan(HomeFragment())
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->

            when (item.itemId) {

                R.id.menu_home -> {
                    tampilkan(HomeFragment())
                    true
                }

                R.id.menu_list -> {
                    tampilkan(ListFragment())
                    true
                }

                R.id.menu_settings -> {
                    tampilkan(SettingsFragment())
                    true
                }

                else -> false
            }
        }
    }

    fun navigateToList() {
        binding.bottomNavigation.selectedItemId =
            R.id.menu_list
    }

    fun bukaDetail(id: Long) {

        supportFragmentManager.beginTransaction()
            .replace(
                R.id.fragmentContainer,
                DetailFragment.newInstance(id)
            )
            .addToBackStack(null)
            .commit()

        binding.bottomNavigation.menu
            .findItem(R.id.menu_list)
            .isChecked = true
    }

    fun tampilkanDaftarPublic() {

        supportFragmentManager.popBackStack()

        binding.bottomNavigation.selectedItemId =
            R.id.menu_list
    }

    fun bukaForm(id: Long = 0L) {

        val intent = android.content.Intent(
            this,
            FormActivity::class.java
        )

        intent.putExtra(FormActivity.EXTRA_ID, id)

        startActivity(intent)
    }

    private fun tampilkan(fragment: Fragment) {

        supportFragmentManager.beginTransaction()
            .replace(
                R.id.fragmentContainer,
                fragment
            )
            .commit()
    }

    override fun onStart() {
        super.onStart()
        Log.d("KampusCare", "MainActivity onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("KampusCare", "MainActivity onResume")
    }

    override fun onPause() {
        Log.d("KampusCare", "MainActivity onPause")
        super.onPause()
    }

    override fun onStop() {
        Log.d("KampusCare", "MainActivity onStop")
        super.onStop()
    }

    override fun onDestroy() {
        Log.d("KampusCare", "MainActivity onDestroy")
        super.onDestroy()
    }
}
