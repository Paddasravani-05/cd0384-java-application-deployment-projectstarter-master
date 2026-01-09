package com.udacity.catpoint.image;

import java.awt.image.BufferedImage;

/**
 * Interface for an image recognition service that can identify if an image contains a cat.
 */
public interface ImageService {
    boolean imageContainsCat(BufferedImage image, float confidenceThreshold);
}
