package com.udacity.catpoint.image;

import java.awt.image.BufferedImage;

/**
 * Interface for image processing services that can identify cats in images.
 * This interface allows for different implementations (AWS Rekognition, mock services, etc.)
 * while providing a consistent API for the security system.
 */
public interface ImageService {
    
    /**
     * Analyzes an image to determine if it contains a cat.
     * 
     * @param image The BufferedImage to analyze
     * @param confidenceThreshold Minimum confidence threshold to consider for cat detection.
     *                           For example, 90.0f would require 90% confidence minimum
     * @return true if the image contains a cat with confidence above the threshold, false otherwise
     */
    boolean imageContainsCat(BufferedImage image, float confidenceThreshold);
}
