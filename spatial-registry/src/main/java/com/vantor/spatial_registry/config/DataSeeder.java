package com.vantor.spatial_registry.config;

import com.vantor.spatial_registry.entity.SpatialAsset;
import com.vantor.spatial_registry.repository.SpatialAssetRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component 
public class DataSeeder implements CommandLineRunner {
  
  private final SpatialAssetRepository repository;

  public DataSeeder(SpatialAssetRepository repository) {
    this.repository = repository;
  }

  @Override
  public void run(String... args) {
    if (repository.count() > 0) {
      return;
    }

    Instant now = Instant.now();

    List<SpatialAsset> seedAssets = List.of(
      // Midwest & Central Logistics Corridors
            new SpatialAsset("LANDSAT-09-STL-01", "OPTICAL", 38.5452, -89.8503, 12.4, now.minus(2, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/LANDSAT-09-STL-01"),
            new SpatialAsset("SENTINEL-1A-ORD-02", "SAR", 41.9742, -87.9073, 74.0, now.minus(5, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/SENTINEL-1A-ORD-02"),
            new SpatialAsset("NOAA-21-MEM-03", "INFRARED", 35.0424, -89.9767, 28.6, now.minus(7, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/NOAA-21-MEM-03"),
            new SpatialAsset("WORLDVIEW-3-MCI-04", "OPTICAL", 39.0997, -94.5786, 6.8, now.minus(11, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/WORLDVIEW-3-MCI-04"),
            new SpatialAsset("CAPELLA-08-OMA-05", "SAR", 41.1183, -95.9125, 81.2, now.minus(14, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/CAPELLA-08-OMA-05"),
            new SpatialAsset("GOES-18-MSP-06", "INFRARED", 44.8848, -93.2223, 45.0, now.minus(19, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/GOES-18-MSP-06"),

            // East Coast Maritime & Air Corridors
            new SpatialAsset("SENTINEL-2A-ORF-07", "OPTICAL", 36.9461, -76.3294, 15.2, now.minus(3, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/SENTINEL-2A-ORF-07"),
            new SpatialAsset("ICEYE-X24-EWR-08", "SAR", 40.6895, -74.1745, 88.5, now.minus(6, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/ICEYE-X24-EWR-08"),
            new SpatialAsset("LANDSAT-09-SAV-09", "OPTICAL", 32.1277, -81.1512, 9.1, now.minus(9, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/LANDSAT-09-SAV-09"),
            new SpatialAsset("MODIS-AQUA-CHS-10", "INFRARED", 32.8986, -80.0405, 34.7, now.minus(13, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/MODIS-AQUA-CHS-10"),
            new SpatialAsset("WORLDVIEW-3-MIA-11", "OPTICAL", 25.7743, -80.1709, 22.0, now.minus(16, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/WORLDVIEW-3-MIA-11"),
            new SpatialAsset("SENTINEL-1A-BOS-12", "SAR", 42.3656, -71.0096, 91.3, now.minus(22, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/SENTINEL-1A-BOS-12"),

            // Gulf & South-Central Hubs
            new SpatialAsset("SENTINEL-2A-HOU-13", "OPTICAL", 29.7355, -95.2665, 18.9, now.minus(4, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/SENTINEL-2A-HOU-13"),
            new SpatialAsset("CAPELLA-08-MSY-14", "SAR", 29.9511, -90.0715, 67.4, now.minus(8, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/CAPELLA-08-MSY-14"),
            new SpatialAsset("GOES-18-DFW-15", "INFRARED", 32.8998, -97.0403, 14.5, now.minus(12, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/GOES-18-DFW-15"),

            // Mountain West & West Coast Corridors
            new SpatialAsset("LANDSAT-09-DEN-16", "OPTICAL", 39.8561, -104.6737, 5.4, now.minus(1, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/LANDSAT-09-DEN-16"),
            new SpatialAsset("NOAA-21-SLC-17", "INFRARED", 40.7899, -111.9791, 19.8, now.minus(10, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/NOAA-21-SLC-17"),
            new SpatialAsset("WORLDVIEW-3-LAX-18", "OPTICAL", 33.7405, -118.2720, 8.0, now.minus(15, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/WORLDVIEW-3-LAX-18"),
            new SpatialAsset("ICEYE-X24-SEA-19", "SAR", 47.2529, -122.4443, 94.6, now.minus(18, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/ICEYE-X24-SEA-19"),
            new SpatialAsset("SENTINEL-2A-SAN-20", "OPTICAL", 32.7157, -117.1611, 11.2, now.minus(21, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/SENTINEL-2A-SAN-20"),
            new SpatialAsset("MODIS-AQUA-PHX-21", "INFRARED", 33.5350, -112.3830, 3.1, now.minus(24, ChronoUnit.HOURS), "https://earthexplorer.usgs.gov/scene/MODIS-AQUA-PHX-21")
    );

    repository.saveAll(seedAssets);
  }
}
