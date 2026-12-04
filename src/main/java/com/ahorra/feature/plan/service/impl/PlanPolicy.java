package com.ahorra.feature.plan.service.impl;

import java.util.Set;

/** The fixed rules of the plan: the split, the starter phase length and which categories are needs. */
final class PlanPolicy {

    static final int NEEDS_PERCENT = 50;
    static final int WANTS_PERCENT = 30;
    static final int SAVINGS_PERCENT = 20;

    static final int STARTER_DAYS = 30;

    static final Set<String> NEEDS_CATEGORIES = Set.of(
            "Food",
            "Transport",
            "Airtime and data",
            "Bills and utilities",
            "Rent",
            "Health",
            "Education"
    );

    private PlanPolicy() {
    }
}
