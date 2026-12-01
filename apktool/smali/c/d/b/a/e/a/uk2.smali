.class public final Lc/d/b/a/e/a/uk2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/nd2;

.field public final synthetic c:Lc/d/b/a/e/a/al2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/al2;Lc/d/b/a/e/a/nd2;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/uk2;->c:Lc/d/b/a/e/a/al2;

    iput-object p2, p0, Lc/d/b/a/e/a/uk2;->b:Lc/d/b/a/e/a/nd2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/uk2;->c:Lc/d/b/a/e/a/al2;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/al2;->b:Lc/d/b/a/e/a/bl2;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/uk2;->b:Lc/d/b/a/e/a/nd2;

    check-cast v0, Lc/d/b/a/e/a/yp;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->k:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/so;

    sget-object v2, Lc/d/b/a/e/a/w2;->d1:Lc/d/b/a/e/a/o2;

    .line 4
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 5
    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_0

    if-eqz v0, :cond_0

    if-eqz v1, :cond_0

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    iget v3, v1, Lc/d/b/a/e/a/nd2;->m:F

    invoke-static {v3}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    move-result-object v3

    const-string v4, "frameRate"

    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget v3, v1, Lc/d/b/a/e/a/nd2;->c:I

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    const-string v4, "bitRate"

    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget v3, v1, Lc/d/b/a/e/a/nd2;->k:I

    iget v4, v1, Lc/d/b/a/e/a/nd2;->l:I

    new-instance v5, Ljava/lang/StringBuilder;

    const/16 v6, 0x17

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "x"

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "resolution"

    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v1, Lc/d/b/a/e/a/nd2;->f:Ljava/lang/String;

    const-string v4, "videoMime"

    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v1, Lc/d/b/a/e/a/nd2;->g:Ljava/lang/String;

    const-string v4, "videoSampleMime"

    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v1, Lc/d/b/a/e/a/nd2;->d:Ljava/lang/String;

    const-string v3, "videoCodec"

    invoke-virtual {v2, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "onMetadataEvent"

    invoke-interface {v0, v1, v2}, Lc/d/b/a/e/a/fa;->c(Ljava/lang/String;Ljava/util/Map;)V

    :cond_0
    return-void
.end method
