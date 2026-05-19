package com.matrusneh.health.data

data class EmergencyGuide(
    val symptom: String,
    val reasons: String,
    val immediateAction: String,
    val careNeeded: String
)

data class SupplementGuide(
    val name: String,
    val purpose: String,
    val timing: String,
    val precautions: String
)

object HealthEducationProvider {
    val emergencyGuides = listOf(
        EmergencyGuide(
            symptom = "Severe Headache / Blurred Vision",
            reasons = "Possible sign of Preeclampsia (High Blood Pressure during pregnancy).",
            immediateAction = "Rest in a dark room and check your Blood Pressure immediately.",
            careNeeded = "Seek emergency medical help if BP is above 140/90."
        ),
        EmergencyGuide(
            symptom = "Vaginal Bleeding",
            reasons = "Could indicate placental issues or preterm labor.",
            immediateAction = "Lie down immediately and use a clean pad to monitor flow.",
            careNeeded = "Call your doctor or go to the emergency room immediately."
        ),
        EmergencyGuide(
            symptom = "Reduced Baby Movement",
            reasons = "Baby might be in distress or experiencing low amniotic fluid.",
            immediateAction = "Drink a cold sweet drink, lie on your left side, and count kicks for 2 hours.",
            careNeeded = "If you don't feel 10 kicks in 2 hours, contact your hospital."
        )
    )

    val supplements = listOf(
        SupplementGuide(
            name = "Folic Acid",
            purpose = "Prevents brain and spine birth defects.",
            timing = "Best taken in the morning, ideally before pregnancy and through first trimester.",
            precautions = "Avoid taking with tea or coffee as it reduces absorption."
        ),
        SupplementGuide(
            name = "Iron & Vitamin C",
            purpose = "Prevents anemia and increases blood volume.",
            timing = "Best on an empty stomach with orange juice for max absorption.",
            precautions = "Do not take with Calcium/Milk; space them at least 2 hours apart."
        ),
        SupplementGuide(
            name = "Calcium & Vitamin D",
            purpose = "Builds baby's bones and protects mother's bone density.",
            timing = "Take after a meal, ideally in the evening.",
            precautions = "Take separately from Iron supplements."
        )
    )
}
