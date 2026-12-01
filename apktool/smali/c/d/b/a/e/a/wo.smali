.class public final Lc/d/b/a/e/a/wo;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/media/AudioManager$OnAudioFocusChangeListener;


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0xe
.end annotation


# instance fields
.field public final a:Landroid/media/AudioManager;

.field public final b:Lc/d/b/a/e/a/vo;

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/vo;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lc/d/b/a/e/a/wo;->f:F

    const-string v0, "audio"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/media/AudioManager;

    iput-object p1, p0, Lc/d/b/a/e/a/wo;->a:Landroid/media/AudioManager;

    iput-object p2, p0, Lc/d/b/a/e/a/wo;->b:Lc/d/b/a/e/a/vo;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/wo;->d:Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/wo;->b()V

    return-void
.end method

.method public final b()V
    .locals 5

    iget-boolean v0, p0, Lc/d/b/a/e/a/wo;->d:Z

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Lc/d/b/a/e/a/wo;->e:Z

    if-nez v0, :cond_2

    iget v0, p0, Lc/d/b/a/e/a/wo;->f:F

    const/4 v3, 0x0

    cmpl-float v0, v0, v3

    if-lez v0, :cond_2

    iget-boolean v0, p0, Lc/d/b/a/e/a/wo;->c:Z

    if-nez v0, :cond_3

    iget-object v0, p0, Lc/d/b/a/e/a/wo;->a:Landroid/media/AudioManager;

    if-eqz v0, :cond_1

    const/4 v3, 0x3

    const/4 v4, 0x2

    invoke-virtual {v0, p0, v3, v4}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;II)I

    move-result v0

    if-ne v0, v2, :cond_0

    move v1, v2

    :cond_0
    :goto_0
    iput-boolean v1, p0, Lc/d/b/a/e/a/wo;->c:Z

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/wo;->b:Lc/d/b/a/e/a/vo;

    invoke-interface {v0}, Lc/d/b/a/e/a/vo;->l()V

    return-void

    :cond_2
    iget-boolean v0, p0, Lc/d/b/a/e/a/wo;->c:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Lc/d/b/a/e/a/wo;->a:Landroid/media/AudioManager;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p0}, Landroid/media/AudioManager;->abandonAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;)I

    move-result v0

    if-nez v0, :cond_0

    move v1, v2

    goto :goto_0

    :cond_3
    return-void
.end method

.method public final onAudioFocusChange(I)V
    .locals 0

    if-lez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-boolean p1, p0, Lc/d/b/a/e/a/wo;->c:Z

    iget-object p1, p0, Lc/d/b/a/e/a/wo;->b:Lc/d/b/a/e/a/vo;

    invoke-interface {p1}, Lc/d/b/a/e/a/vo;->l()V

    return-void
.end method
