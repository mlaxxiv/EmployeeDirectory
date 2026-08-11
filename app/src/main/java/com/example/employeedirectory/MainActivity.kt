package com.example.employeedirectory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.employeedirectory.ui.theme.EmployeeDirectoryTheme
import androidx.compose.material3.ExperimentalMaterial3Api

val employees = mutableStateListOf(
    mutableMapOf(
        "employeeId" to "EMP-001",
        "name" to "John Santos",
        "position" to "Mine Supervisor",
        "department" to "Operations",
        "status" to "Active"
    ),
    mutableMapOf(
        "employeeId" to "EMP-002",
        "name" to "Maria Cruz",
        "position" to "Safety Officer",
        "department" to "Safety",
        "status" to "On Leave"
    ),
    mutableMapOf(
        "employeeId" to "EMP-003",
        "name" to "Peter Reyes",
        "position" to "Equipment Operator",
        "department" to "Operations",
        "status" to "Active"
    )
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            EmployeeDirectoryTheme {
                EmployeeApp()
            }
        }
    }
}

@Composable
fun EmployeeApp() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "directory"
    ) {

        composable("directory") {
            EmployeeDirectoryScreen(
                onAddEmployee = {
                    navController.navigate("add_employee")
                }
            )
        }

        composable("add_employee") {
            AddEmployeeScreen(
                onBack = {
                    navController.popBackStack()
                },
                onSaved = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeDirectoryScreen(
    onAddEmployee: () -> Unit
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Employee Directory",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        },

        floatingActionButton = {

            FloatingActionButton(
                onClick = onAddEmployee,
                containerColor = Color(0xFFE0E9FF),
                contentColor = Color(0xFF246BEB),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Employee"
                )
            }
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {

            Spacer(modifier = Modifier.height(8.dp))

            OverviewCard()

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Employee List",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                items(
                    items = employees,
                    key = { employee ->
                        employee["employeeId"] ?: ""
                    }
                ) { employee ->

                    EmployeeCard(employee)
                }
            }
        }
    }
}

@Composable
fun OverviewCard() {

    Card(
        modifier = Modifier.width(100.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Text(
                text = "Overview",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.labelMedium
            )

            Text(
                text = "Total Employees",
                style = MaterialTheme.typography.labelMedium,
                color = Color.Gray
            )

            Text(
                text = employees.size.toString(),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun EmployeeCard(
    employee: MutableMap<String, String>
) {

    val name = employee["name"] ?: ""
    val position = employee["position"] ?: ""
    val department = employee["department"] ?: ""
    val status = employee["status"] ?: ""

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 12.dp,
                    vertical = 14.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {

            InitialsCircle(name)

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = name,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = position,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )

                Text(
                    text = department,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(4.dp))

                StatusBadge(status)
            }

            IconButton(
                onClick = {
                    employees.remove(employee)
                }
            ) {

                Icon(
                    imageVector = Icons.Default.DeleteOutline,
                    contentDescription = "Delete Employee",
                    tint = Color(0xFFD00000)
                )
            }
        }
    }
}

@Composable
fun InitialsCircle(name: String) {

    val initials = name
        .split(" ")
        .filter { it.isNotEmpty() }
        .take(2)
        .joinToString("") {
            it.first().uppercase()
        }

    Box(
        modifier = Modifier
            .size(42.dp)
            .background(
                color = Color(0xFFE0E9FF),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = initials,
            color = Color(0xFF246BEB),
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun StatusBadge(status: String) {

    val backgroundColor =
        if (status == "Active") {
            Color(0xFFE0F5EF)
        } else {
            Color(0xFFFFF0D9)
        }

    val textColor =
        if (status == "Active") {
            Color(0xFF159B78)
        } else {
            Color(0xFFE89A18)
        }

    Box(
        modifier = Modifier
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(
                horizontal = 9.dp,
                vertical = 3.dp
            )
    ) {

        Text(
            text = status,
            color = textColor,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEmployeeScreen(
    onBack: () -> Unit,
    onSaved: () -> Unit
) {

    var employeeId by remember {
        mutableStateOf("")
    }

    var name by remember {
        mutableStateOf("")
    }

    var position by remember {
        mutableStateOf("")
    }

    var department by remember {
        mutableStateOf("")
    }

    var status by remember {
        mutableStateOf("Active")
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    Scaffold(
        topBar = {

            TopAppBar(

                title = {
                    Text(
                        text = "Add Employee",
                        fontWeight = FontWeight.Bold
                    )
                },

                navigationIcon = {

                    IconButton(
                        onClick = onBack
                    ) {

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {

            Spacer(modifier = Modifier.height(12.dp))

            EmployeeInput(
                value = employeeId,
                onValueChange = {
                    employeeId = it
                },
                placeholder = "Employee ID"
            )

            Spacer(modifier = Modifier.height(12.dp))

            EmployeeInput(
                value = name,
                onValueChange = {
                    name = it
                },
                placeholder = "Name"
            )

            Spacer(modifier = Modifier.height(12.dp))

            EmployeeInput(
                value = position,
                onValueChange = {
                    position = it
                },
                placeholder = "Position"
            )

            Spacer(modifier = Modifier.height(12.dp))

            EmployeeInput(
                value = department,
                onValueChange = {
                    department = it
                },
                placeholder = "Department"
            )

            Spacer(modifier = Modifier.height(12.dp))

            StatusDropdown(
                status = status,
                onStatusChanged = {
                    status = it
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            Button(
                onClick = {

                    if (
                        employeeId.isBlank() ||
                        name.isBlank() ||
                        position.isBlank() ||
                        department.isBlank()
                    ) {
                        errorMessage = "Please fill in all fields"
                        return@Button
                    }

                    if (employees.any { it["employeeId"] == employeeId }) {
                        errorMessage = "Employee ID already exists"
                        return@Button
                    }

                    employees.add(
                        mutableMapOf(
                            "employeeId" to employeeId,
                            "name" to name,
                            "position" to position,
                            "department" to department,
                            "status" to status
                        )
                    )

                    errorMessage = ""

                    onSaved()
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),

                shape = RoundedCornerShape(10.dp)
            ) {

                Text(
                    text = "Save",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun EmployeeInput(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,

        placeholder = {
            Text(
                text = placeholder,
                color = Color(0xFF687386)
            )
        },

        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),

        shape = RoundedCornerShape(10.dp),

        singleLine = true
    )
}

@Composable
fun StatusDropdown(
    status: String,
    onStatusChanged: (String) -> Unit
) {

    var expanded by remember {
        mutableStateOf(false)
    }

    Box(
        modifier = Modifier.fillMaxWidth()
    ) {

        OutlinedTextField(
            value = status,
            onValueChange = {},
            readOnly = true,

            label = {
                Text("Status")
            },

            trailingIcon = {

                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = "Select Status"
                )
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(10.dp)
        )

        Box(
            modifier = Modifier
                .matchParentSize()
                .background(Color.Transparent)
                .clickable {
                    expanded = true
                }
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            }
        ) {

            DropdownMenuItem(
                text = {
                    Text("Active")
                },
                onClick = {
                    onStatusChanged("Active")
                    expanded = false
                }
            )

            DropdownMenuItem(
                text = {
                    Text("On Leave")
                },
                onClick = {
                    onStatusChanged("On Leave")
                    expanded = false
                }
            )
        }
    }
}