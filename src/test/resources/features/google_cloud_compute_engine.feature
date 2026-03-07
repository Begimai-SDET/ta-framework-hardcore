Feature: Google Cloud Pricing Calculator - Compute Engine

  Background:
    Given user opens Google Cloud Pricing Calculator

  @Smoke @QuickTest
  Scenario Outline: Calculate estimate for different number of instances
    When user adds Compute Engine with "<instances>" instances
    Then estimate total cost should be displayed

    Examples:
      | instances |
      | 1 |
      | 4 |
