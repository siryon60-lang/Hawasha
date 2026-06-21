package com.example

import org.junit.Test
import java.io.File
import javax.imageio.ImageIO
import java.awt.image.BufferedImage
import java.awt.Graphics2D
import java.awt.RenderingHints
import java.awt.geom.Ellipse2D

class ExampleUnitTest {
    @Test
    fun cropIconToCircle() {
        val pathsToTry = listOf(
            "src/main/res/drawable/",
            "app/src/main/res/drawable/",
            "/app/src/main/res/drawable/",
            "../app/src/main/res/drawable/"
        )
        
        var drawableDir: File? = null
        for (path in pathsToTry) {
            val f = File(path)
            if (f.exists() && f.isDirectory) {
                drawableDir = f
                break
            }
        }
        
        if (drawableDir == null) {
            println("Drawable directory not found!")
            return
        }
        
        println("Found drawable dir: ${drawableDir.absolutePath}")
        
        val files = drawableDir.listFiles { _, name -> (name.startsWith("hawasha_icon") || name.startsWith("hawasha_brand_logo") || name.startsWith("img_hawasha_app_icon") || name.startsWith("img_hawasha_logo_white")) && name.endsWith(".jpg") }
        if (files == null || files.isEmpty()) {
            println("No matching hawasha logo jpg files found!")
            return
        }
        
        // Sort to get the latest generated image
        val sourceFile = files.sortedByDescending { it.name }.first()
        println("Using source image: ${sourceFile.absolutePath}")
        
        val srcImage = ImageIO.read(sourceFile)
        val width = srcImage.width
        val height = srcImage.height
        
        // Dynamic search for green circle boundary from top-left corner (0,0) along diagonal
        var transitionX = 0
        for (i in 0 until width / 2) {
            val rgb = srcImage.getRGB(i, i)
            val r = (rgb ushr 16) and 0xff
            val g = (rgb ushr 8) and 0xff
            val b = rgb and 0xff
            // Check for transition from white to the logo green
            if (r < 220 && g > 100 && g > r && g > b) {
                transitionX = i
                break
            }
        }
        
        println("Detected green circle transition at screen coordinate: ($transitionX, $transitionX)")
        
        val cx = width / 2.0
        val cy = height / 2.0
        
        // Calculate dynamic radius. Add 1.5 pixels of inner padding to avoid any white halo.
        val dx = cx - transitionX
        val dy = cy - transitionX
        val rawRadius = Math.sqrt(dx * dx + dy * dy)
        val radius = rawRadius - 1.5
        val diameter = radius * 2.0
        
        println("Dynamic radius calculated: $radius px, Diameter: $diameter px (Raw: $rawRadius px)")
        
        // Create an ARGB (transparent) buffered image
        val dstImage = BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB)
        val g2 = dstImage.createGraphics()
        
        // Enable high-quality sub-pixel antialiasing
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON)
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY)
        
        // Create circle shape clip zone
        val clip = Ellipse2D.Double(cx - radius, cy - radius, diameter, diameter)
        g2.clip = clip
        
        // Draw the source image onto the masked destination image
        g2.drawImage(srcImage, 0, 0, null)
        g2.dispose()
        
        val outputFile = File(drawableDir, "hawasha_icon_round.png")
        ImageIO.write(dstImage, "png", outputFile)
        println("Successfully generated circular transparent icon at: ${outputFile.absolutePath}")
    }

    @Test
    fun findMismatchedBraces() {
        val pathsToTry = listOf(
            "src/main/java/com/example/ui/HawashaUI.kt",
            "app/src/main/java/com/example/ui/HawashaUI.kt",
            "/app/src/main/java/com/example/ui/HawashaUI.kt",
            "../app/src/main/java/com/example/ui/HawashaUI.kt"
        )
        var file: File? = null
        for (path in pathsToTry) {
            val f = File(path)
            if (f.exists()) {
                file = f
                break
            }
        }
        if (file == null) {
            println("HawashaUI.kt not found!")
            return
        }
        val lines = file.readLines(Charsets.UTF_8)
        var braceCount = 0
        var inString = false
        var inLineComment = false
        var inBlockComment = false
        
        var currentFunc: String? = null
        var currentFuncLine = -1
        
        for (lineIdx in lines.indices) {
            val lineNum = lineIdx + 1
            val origLine = lines[lineIdx]
            
            val trimmed = origLine.trim()
            if (braceCount == 0 && (trimmed.startsWith("fun ") || trimmed.startsWith("class ") || (trimmed.startsWith("@Composable") && lineIdx + 1 < lines.size && lines[lineIdx+1].trim().startsWith("fun ")))) {
                currentFunc = trimmed
                currentFuncLine = lineNum
            }
            
            var i = 0
            var escaped = false
            while (i < origLine.length) {
                val c = origLine[i]
                if (inLineComment) {
                    break
                }
                if (inBlockComment) {
                    if (c == '*' && i + 1 < origLine.length && origLine[i + 1] == '/') {
                        inBlockComment = false
                        i++
                    }
                } else if (inString) {
                    if (c == '\\') {
                        escaped = !escaped
                    } else if (c == '"' && !escaped) {
                        inString = false
                    } else {
                        escaped = false
                    }
                } else {
                    if (c == '/' && i + 1 < origLine.length && origLine[i + 1] == '/') {
                        inLineComment = true
                        break
                    }
                    if (c == '/' && i + 1 < origLine.length && origLine[i + 1] == '*') {
                        inBlockComment = true
                        i++
                    } else if (c == '"') {
                        inString = true
                        escaped = false
                    } else if (c == '{') {
                        braceCount++
                    } else if (c == '}') {
                        braceCount--
                        if (braceCount == 0 && currentFunc != null) {
                            println("CLOSED: fun at line $currentFuncLine: $currentFunc")
                            currentFunc = null
                        }
                    }
                }
                i++
            }
            inLineComment = false
            
            if (braceCount < 0) {
                println("ERROR: Negative brace count at line $lineNum: $origLine")
                braceCount = 0
                currentFunc = null
            }
            
            if (braceCount > 0 && currentFunc != null && lineNum > currentFuncLine) {
                if (trimmed.startsWith("fun ") || (trimmed.startsWith("@Composable") && lineIdx + 1 < lines.size && lines[lineIdx+1].trim().startsWith("fun "))) {
                    println("WARNING: New function starting at line $lineNum but current function '$currentFunc' at line $currentFuncLine is still open (braceCount=$braceCount)")
                }
            }
        }
        println("Final brace count at end of file = $braceCount")
    }
}
