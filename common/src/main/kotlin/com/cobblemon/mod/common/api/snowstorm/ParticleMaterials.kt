import com.cobblemon.mod.common.client.render.shader.CobblemonShaders
import com.mojang.blaze3d.platform.GlStateManager
import com.mojang.blaze3d.systems.RenderSystem
import net.minecraft.client.renderer.RenderStateShard
import net.minecraft.client.renderer.RenderType
import net.minecraft.client.particle.ParticleRenderType
import com.mojang.blaze3d.vertex.DefaultVertexFormat
import com.mojang.blaze3d.vertex.VertexFormat
import net.minecraft.client.renderer.texture.TextureAtlas

object ParticleMaterials {

    private val ALPHA_RENDER_TYPE: RenderType = RenderType.create(
        "cobblemon_particle_alpha",
        DefaultVertexFormat.PARTICLE,
        VertexFormat.Mode.QUADS,
        256,   // Buffer size
        false, // affectsCrumbling
        false, // sortOnUpload
        RenderType.CompositeState.builder()
            // Note: In 1.21.4, ShaderStateShard usually takes the ShaderProgram directly,
            // so drop the lambda if CobblemonShaders.PARTICLE_CUTOUT is already a ShaderProgram.
            // TODO: 1.21.4
            //.setShaderState(RenderStateShard.ShaderStateShard(CobblemonShaders.PARTICLE_CUTOUT))
            //.setTextureState(RenderStateShard.TextureStateShard(TextureAtlas.LOCATION_PARTICLES, false, false))
            .setTransparencyState(object : RenderStateShard.TransparencyStateShard("alpha_transparency", {
                RenderSystem.enableBlend()
                RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA)
            }, {
                RenderSystem.disableBlend()
                RenderSystem.defaultBlendFunc()
            }) {})
            .setDepthTestState(RenderStateShard.LEQUAL_DEPTH_TEST)
            .setWriteMaskState(RenderStateShard.COLOR_DEPTH_WRITE)
            .createCompositeState(false)
    )

    // 2. Instantiate the final ParticleRenderType with a String and the RenderType
    val ALPHA = ParticleRenderType("ALPHA", ALPHA_RENDER_TYPE)

    // ---------------------------------------------------------

    // Repeat the process for ADD
    private val ADD_RENDER_TYPE: RenderType = RenderType.create(
        "cobblemon_particle_add",
        DefaultVertexFormat.PARTICLE,
        VertexFormat.Mode.QUADS,
        256,
        false,
        false,
        RenderType.CompositeState.builder()
            // TODO: 1.21.4
            //.setShaderState(RenderStateShard.ShaderStateShard(CobblemonShaders.PARTICLE_BLEND))
            //.setTextureState(RenderStateShard.TextureStateShard(TextureAtlas.LOCATION_PARTICLES, false, false))
            .setTransparencyState(object : RenderStateShard.TransparencyStateShard("add_transparency", {
                RenderSystem.enableBlend()
                RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA)
            }, {
                RenderSystem.disableBlend()
                RenderSystem.defaultBlendFunc()
            }) {})
            .setDepthTestState(RenderStateShard.LEQUAL_DEPTH_TEST)
            .setWriteMaskState(RenderStateShard.COLOR_DEPTH_WRITE)
            .createCompositeState(false)
    )

    val ADD = ParticleRenderType("ADD", ADD_RENDER_TYPE)

    // ---------------------------------------------------------

    // BLEND RenderType
    private val BLEND_RENDER_TYPE: RenderType = RenderType.create(
        "cobblemon_particle_blend",
        DefaultVertexFormat.PARTICLE,
        VertexFormat.Mode.QUADS,
        256,
        false,
        false,
        RenderType.CompositeState.builder()
            // TODO: 1.21.4
            //.setShaderState(RenderStateShard.ShaderStateShard(CobblemonShaders.PARTICLE_BLEND))
            //.setTextureState(RenderStateShard.TextureStateShard(TextureAtlas.LOCATION_PARTICLES, false, false))
            .setTransparencyState(object : RenderStateShard.TransparencyStateShard("blend_transparency", {
                RenderSystem.enableBlend()
                RenderSystem.blendFunc(GlStateManager.SourceFactor.DST_COLOR, GlStateManager.DestFactor.ZERO)
            }, {
                RenderSystem.disableBlend()
                RenderSystem.defaultBlendFunc()
            }) {})
            .setDepthTestState(RenderStateShard.LEQUAL_DEPTH_TEST)
            .setWriteMaskState(RenderStateShard.COLOR_DEPTH_WRITE)
            .createCompositeState(false)
    )

    val BLEND = ParticleRenderType("BLEND", BLEND_RENDER_TYPE)

    // ---------------------------------------------------------

    // OPAQUE RenderType
    private val OPAQUE_RENDER_TYPE: RenderType = RenderType.create(
        "cobblemon_particle_opaque",
        DefaultVertexFormat.PARTICLE,
        VertexFormat.Mode.QUADS,
        256,
        false,
        false,
        RenderType.CompositeState.builder()
            // TODO: 1.21.4
            //.setShaderState(RenderStateShard.ShaderStateShard(CobblemonShaders.PARTICLE_BLEND))
            //.setTextureState(RenderStateShard.TextureStateShard(TextureAtlas.LOCATION_PARTICLES, false, false))
            .setTransparencyState(object : RenderStateShard.TransparencyStateShard("opaque_transparency", {
                RenderSystem.enableBlend()
                RenderSystem.blendFunc(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE)
            }, {
                RenderSystem.disableBlend()
                RenderSystem.defaultBlendFunc()
            }) {})
            .setDepthTestState(RenderStateShard.LEQUAL_DEPTH_TEST)
            .setWriteMaskState(RenderStateShard.COLOR_DEPTH_WRITE)
            .createCompositeState(false)
    )

    val OPAQUE = ParticleRenderType("OPAQUE", OPAQUE_RENDER_TYPE)
}