.class public Lc/d/b/b/e0/b;
.super Landroid/animation/AnimatorListenerAdapter;
.source ""


# instance fields
.field public final synthetic a:Lc/d/b/b/n/c;

.field public final synthetic b:Landroid/graphics/drawable/Drawable;


# direct methods
.method public constructor <init>(Lcom/google/android/material/transformation/FabTransformationBehavior;Lc/d/b/b/n/c;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    iput-object p2, p0, Lc/d/b/b/e0/b;->a:Lc/d/b/b/n/c;

    iput-object p3, p0, Lc/d/b/b/e0/b;->b:Landroid/graphics/drawable/Drawable;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Lc/d/b/b/e0/b;->a:Lc/d/b/b/n/c;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lc/d/b/b/n/c;->setCircularRevealOverlayDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Lc/d/b/b/e0/b;->a:Lc/d/b/b/n/c;

    iget-object v0, p0, Lc/d/b/b/e0/b;->b:Landroid/graphics/drawable/Drawable;

    invoke-interface {p1, v0}, Lc/d/b/b/n/c;->setCircularRevealOverlayDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method
