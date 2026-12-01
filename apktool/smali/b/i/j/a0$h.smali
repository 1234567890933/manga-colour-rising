.class public Lb/i/j/a0$h;
.super Lb/i/j/a0$g;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/i/j/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation


# instance fields
.field public o:Lb/i/d/b;

.field public p:Lb/i/d/b;

.field public q:Lb/i/d/b;


# direct methods
.method public constructor <init>(Lb/i/j/a0;Landroid/view/WindowInsets;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lb/i/j/a0$g;-><init>(Lb/i/j/a0;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lb/i/j/a0$h;->o:Lb/i/d/b;

    iput-object p1, p0, Lb/i/j/a0$h;->p:Lb/i/d/b;

    iput-object p1, p0, Lb/i/j/a0$h;->q:Lb/i/d/b;

    return-void
.end method


# virtual methods
.method public f()Lb/i/d/b;
    .locals 1

    iget-object v0, p0, Lb/i/j/a0$h;->p:Lb/i/d/b;

    if-nez v0, :cond_0

    iget-object v0, p0, Lb/i/j/a0$e;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->getMandatorySystemGestureInsets()Landroid/graphics/Insets;

    move-result-object v0

    invoke-static {v0}, Lb/i/d/b;->b(Landroid/graphics/Insets;)Lb/i/d/b;

    move-result-object v0

    iput-object v0, p0, Lb/i/j/a0$h;->p:Lb/i/d/b;

    :cond_0
    iget-object v0, p0, Lb/i/j/a0$h;->p:Lb/i/d/b;

    return-object v0
.end method

.method public i(IIII)Lb/i/j/a0;
    .locals 1

    iget-object v0, p0, Lb/i/j/a0$e;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/view/WindowInsets;->inset(IIII)Landroid/view/WindowInsets;

    move-result-object p1

    invoke-static {p1}, Lb/i/j/a0;->i(Landroid/view/WindowInsets;)Lb/i/j/a0;

    move-result-object p1

    return-object p1
.end method

.method public n(Lb/i/d/b;)V
    .locals 0

    return-void
.end method
