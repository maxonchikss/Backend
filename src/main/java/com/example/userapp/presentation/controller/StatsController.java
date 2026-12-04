package com.example.userapp.presentation.controller;

import com.example.userapp.application.service.SaleService;
import com.example.userapp.model.Sale;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    @Autowired
    private SaleService saleService;

    @GetMapping("/generate")
    public String generateData() {
        List<Sale> sales = saleService.generateAndSave();
        return "Generated " + sales.size() + " sales records";
    }

    @GetMapping("/line")
    public ResponseEntity<byte[]> getLineChart() {
        List<Sale> sales = saleService.getAll();
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (Sale sale : sales) {
            dataset.addValue(sale.getSalesCount(), "Sales", sale.getSaleDate().toString());
        }
        JFreeChart chart = ChartFactory.createLineChart(
                "Sales Over Time", "Date", "Count", dataset, PlotOrientation.VERTICAL, false, true, false);
        return createImageResponse(chart);
    }

    @GetMapping("/bar")
    public ResponseEntity<byte[]> getBarChart() {
        List<Sale> sales = saleService.getAll();
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        Map<String, Integer> artistSales = new HashMap<>();
        for (Sale sale : sales) {
            artistSales.put(sale.getArtist(), artistSales.getOrDefault(sale.getArtist(), 0) + sale.getSalesCount());
        }
        for (Map.Entry<String, Integer> entry : artistSales.entrySet()) {
            dataset.addValue(entry.getValue(), "Sales", entry.getKey());
        }
        JFreeChart chart = ChartFactory.createBarChart(
                "Top Artists", "Artist", "Total Sales", dataset, PlotOrientation.VERTICAL, false, true, false);
        return createImageResponse(chart);
    }

    @GetMapping("/pie")
    public ResponseEntity<byte[]> getPieChart() {
        List<Sale> sales = saleService.getAll();
        DefaultPieDataset dataset = new DefaultPieDataset();
        Map<String, Integer> artistSales = new HashMap<>();
        for (Sale sale : sales) {
            artistSales.put(sale.getArtist(), artistSales.getOrDefault(sale.getArtist(), 0) + sale.getSalesCount());
        }
        for (Map.Entry<String, Integer> entry : artistSales.entrySet()) {
            dataset.setValue(entry.getKey(), entry.getValue());
        }
        JFreeChart chart = ChartFactory.createPieChart(
                "Sales Distribution", dataset, true, true, false);
        return createImageResponse(chart);
    }

    private ResponseEntity<byte[]> createImageResponse(JFreeChart chart) {
        try {
            BufferedImage image = chart.createBufferedImage(800, 600);
            Graphics2D g2d = image.createGraphics();
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));
            g2d.setFont(new Font("Serif", Font.BOLD, 40));
            g2d.setColor(Color.RED);
            g2d.drawString("Maxim Nikishin", 50, 50);
            g2d.dispose();

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(image, "png", baos);
            byte[] imageBytes = baos.toByteArray();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.IMAGE_PNG);
            return new ResponseEntity<>(imageBytes, headers, HttpStatus.OK);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}