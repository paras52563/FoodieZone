package com.example.foodiezone;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    ListView foodView;
    public static List<Food> foodList;

    FoodAdapter adapter;

    EditText searchBar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        foodView = findViewById(R.id.foodView);
        searchBar = findViewById(R.id.searchBar);

        foodList = new ArrayList<>();


        foodList = new ArrayList<>();

        foodList.add(new Food("Veg Pizza", "₹250", R.drawable.pizza,
                "Deliciovus cheesy pizza with fresh vegetables and herbs.\n" +
                        "Crispy thin crust baked to perfection.\n" +
                        "Topped with tomatoes, bell peppers, onions, and olives.\n" +
                        "Sprinkled with oregano and chili flakes for flavor.\n" +
                        "Perfect for parties or family dinners.\n" +
                        "Pairs well with soft drinks or garlic bread.\n" +
                        "Vegetarian delight suitable for all ages.\n" +
                        "Can be customized with extra vegetables or cheese.\n" +
                        "Aromatic and colorful presentation.\n" +
                        "Loved by kids and adults alike.\n" +
                        "Ideal for cozy evenings or celebrations.\n"));

        foodList.add(new Food("Paneer Burger", "₹120", R.drawable.burger,
                "Juicy paneer patty with lettuce, tomato, and cheese.\n" +
                        "Served with a soft bun and sauces.\n" +
                        "Accompanied by crispy fries on the side.\n" +
                        "Perfect vegetarian option for lunch or snack.\n" +
                        "Tasty and filling for all ages.\n" +
                        "Freshly prepared with healthy ingredients.\n" +
                        "Soft bun with perfectly grilled paneer.\n" +
                        "Ideal for street food lovers.\n" +
                        "Pairs well with soft drinks or shakes.\n" +
                        "A quick and satisfying meal.\n" +
                        "Loved by students and office-goers alike.\n"));

        foodList.add(new Food("Veg Pasta", "₹180", R.drawable.pasta,
                "Creamy pasta cooked with vegetables and Italian herbs.\n" +
                        "Includes bell peppers, carrots, peas, and broccoli.\n" +
                        "Can be served with tomato sauce or white sauce.\n" +
                        "Sprinkled with parmesan cheese.\n" +
                        "Pairs well with garlic bread or salad.\n" +
                        "A wholesome vegetarian meal.\n" +
                        "Rich, creamy, and full of flavor.\n" +
                        "Easy to prepare for quick dinners.\n" +
                        "Loved by kids and adults alike.\n" +
                        "Perfect for cozy evenings or parties.\n" +
                        "A healthy comfort food option.\n"));

        foodList.add(new Food("Veg Sandwich", "₹90", R.drawable.sandwich,
                "Healthy sandwich with fresh vegetables and cheese.\n" +
                        "Cucumber, lettuce, tomato, and bell peppers inside soft bread.\n" +
                        "Can add sauces like mint chutney or tomato ketchup.\n" +
                        "Light breakfast or snack option.\n" +
                        "Toasted or regular style.\n" +
                        "Quick and easy to prepare.\n" +
                        "Perfect for kids’ lunchboxes.\n" +
                        "Can be served with a side of fries or salad.\n" +
                        "Fresh and crunchy vegetables inside.\n" +
                        "Ideal for a light, satisfying meal.\n" +
                        "Loved as a quick snack by everyone.\n"));

        foodList.add(new Food("Ice Cream", "₹70", R.drawable.icecream,
                "Refreshing vegetarian ice cream in multiple flavors.\n" +
                        "Chocolate, vanilla, strawberry, or mango options.\n" +
                        "Served in cones, cups, or sundaes.\n" +
                        "Topped with chocolate syrup, nuts, or sprinkles.\n" +
                        "Perfect dessert or party treat.\n" +
                        "A sweet delight for hot summer days.\n" +
                        "Loved by children and adults.\n" +
                        "Available in single or multiple scoops.\n" +
                        "Pairs well with cakes or brownies.\n" +
                        "Easy to enjoy anytime as a dessert.\n" +
                        "Ideal for celebrations and gatherings.\n"));

        foodList.add(new Food("French Fries", "₹60", R.drawable.fries,
                "Golden crispy french fries.\n" +
                        "Seasoned with salt and optional chili powder.\n" +
                        "Perfect side dish for sandwiches or burgers.\n" +
                        "Served with ketchup or cheese dip.\n" +
                        "Quick snack or appetizer.\n" +
                        "Loved by kids and adults alike.\n" +
                        "Can be served in restaurants or at home.\n" +
                        "Perfect for movie nights or parties.\n" +
                        "Crunchy on the outside, soft inside.\n" +
                        "Affordable and filling snack.\n" +
                        "Pairs well with burgers and sandwiches.\n"));

        foodList.add(new Food("Paneer Tikka", "₹220", R.drawable.paneertikka,
                "Grilled paneer cubes marinated in spicy yogurt.\n" +
                        "Served with onion rings and green chutney.\n" +
                        "Soft inside and slightly charred outside.\n" +
                        "Popular vegetarian starter.\n" +
                        "Pairs well with naan or roti.\n" +
                        "Rich in protein and flavor.\n" +
                        "Perfect for parties and get-togethers.\n" +
                        "Light yet satisfying dish.\n" +
                        "Aromatic spices enhance the taste.\n" +
                        "Loved by paneer lovers everywhere.\n" +
                        "Can be served as appetizer or main dish.\n"));

        foodList.add(new Food("Momos", "₹100", R.drawable.momos,
                "Steamed dumplings filled with vegetables.\n" +
                        "Served with spicy red chutney.\n" +
                        "Soft, juicy, and flavorful.\n" +
                        "Popular vegetarian snack or appetizer.\n" +
                        "Perfect for light meals or tea-time.\n" +
                        "Easy to cook at home or buy from street vendors.\n" +
                        "Pairs well with sauces or soup.\n" +
                        "Loved by all age groups.\n" +
                        "Healthy option compared to fried snacks.\n" +
                        "A delightful bite for snack lovers.\n" +
                        "Great for parties and casual gatherings.\n"));

        foodList.add(new Food("Dosa", "₹90", R.drawable.dosa,
                "Crispy South Indian rice crepe.\n" +
                        "Served with coconut chutney and sambar.\n" +
                        "Can be plain or masala dosa with spiced potato filling.\n" +
                        "Light and healthy breakfast option.\n" +
                        "Loved across India.\n" +
                        "Easy to prepare at home.\n" +
                        "Pairs well with chutneys and sambar.\n" +
                        "Gluten-free and healthy option.\n" +
                        "Perfect for breakfast or dinner.\n" +
                        "Crispy and soft texture.\n" +
                        "Popular South Indian delicacy.\n"));

        foodList.add(new Food("Idli", "₹50", R.drawable.idli,
                "Soft steamed rice cakes.\n" +
                        "Served with sambar and coconut chutney.\n" +
                        "Healthy and low-calorie breakfast.\n" +
                        "Light and easily digestible.\n" +
                        "Popular South Indian dish.\n" +
                        "Perfect for kids and elders.\n" +
                        "Can be paired with chutneys of choice.\n" +
                        "Soft, fluffy, and nutritious.\n" +
                        "Quick breakfast option.\n" +
                        "Loved across India.\n" +
                        "A wholesome vegetarian start to the day.\n"));


        adapter = new FoodAdapter(this, foodList);
        foodView.setAdapter(adapter);

        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });


        foodView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Food clickedFood = foodList.get(position);

                Toast.makeText(MainActivity.this,
                        "You selected: " + clickedFood.getName(),
                        Toast.LENGTH_SHORT).show();


                Intent intent = new Intent(MainActivity.this, foodDetailsActivity.class);
                intent.putExtra("foodName", clickedFood.getName());
                intent.putExtra("foodPrice", clickedFood.getPrice());
                intent.putExtra("foodImage", clickedFood.getImageId());
                intent.putExtra("foodDesc", clickedFood.getDescription());
                startActivity(intent);
            }
        });
    }

    private void filter(String text) {
        List<Food> filteredList = new ArrayList<>();
        for (Food food : foodList) {
            if (food.getName().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(food);
            }
        }
        adapter.updateList(filteredList);
    }
}