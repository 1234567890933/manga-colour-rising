.class public Lc/c/a/a/h$d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/c/a/a/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final b:F

.field public final c:F

.field public final d:J

.field public final e:F

.field public final f:F

.field public final synthetic g:Lc/c/a/a/h;


# direct methods
.method public constructor <init>(Lc/c/a/a/h;FFFF)V
    .locals 0

    iput-object p1, p0, Lc/c/a/a/h$d;->g:Lc/c/a/a/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p4, p0, Lc/c/a/a/h$d;->b:F

    iput p5, p0, Lc/c/a/a/h$d;->c:F

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p4

    iput-wide p4, p0, Lc/c/a/a/h$d;->d:J

    iput p2, p0, Lc/c/a/a/h$d;->e:F

    iput p3, p0, Lc/c/a/a/h$d;->f:F

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, Lc/c/a/a/h$d;->d:J

    sub-long/2addr v0, v2

    long-to-float v0, v0

    const/high16 v1, 0x3f800000    # 1.0f

    mul-float/2addr v0, v1

    iget-object v2, p0, Lc/c/a/a/h$d;->g:Lc/c/a/a/h;

    .line 2
    iget v2, v2, Lc/c/a/a/h;->c:I

    int-to-float v2, v2

    div-float/2addr v0, v2

    .line 3
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    move-result v0

    iget-object v2, p0, Lc/c/a/a/h$d;->g:Lc/c/a/a/h;

    .line 4
    iget-object v2, v2, Lc/c/a/a/h;->b:Landroid/view/animation/Interpolator;

    .line 5
    invoke-interface {v2, v0}, Landroid/view/animation/Interpolator;->getInterpolation(F)F

    move-result v0

    .line 6
    iget v2, p0, Lc/c/a/a/h$d;->e:F

    iget v3, p0, Lc/c/a/a/h$d;->f:F

    invoke-static {v3, v2, v0, v2}, Lc/a/a/a/a;->a(FFFF)F

    move-result v2

    iget-object v3, p0, Lc/c/a/a/h$d;->g:Lc/c/a/a/h;

    invoke-virtual {v3}, Lc/c/a/a/h;->l()F

    move-result v3

    div-float/2addr v2, v3

    iget-object v3, p0, Lc/c/a/a/h$d;->g:Lc/c/a/a/h;

    iget v4, p0, Lc/c/a/a/h$d;->b:F

    iget v5, p0, Lc/c/a/a/h$d;->c:F

    invoke-virtual {v3, v2, v4, v5}, Lc/c/a/a/h;->m(FFF)V

    cmpg-float v0, v0, v1

    if-gez v0, :cond_0

    iget-object v0, p0, Lc/c/a/a/h$d;->g:Lc/c/a/a/h;

    .line 7
    iget-object v0, v0, Lc/c/a/a/h;->i:Landroid/widget/ImageView;

    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method
