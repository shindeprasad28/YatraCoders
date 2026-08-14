package com.yatracoders.model;

/** Immutable content model used by the marketplace view. */
public record Product(String brand, String name, String price, String reviews, String imageUrl, boolean rentable) { }