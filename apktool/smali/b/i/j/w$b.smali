.class public Lb/i/j/w$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/i/j/w;->f(Lb/i/j/z;)Lb/i/j/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb/i/j/z;

.field public final synthetic b:Landroid/view/View;


# direct methods
.method public constructor <init>(Lb/i/j/w;Lb/i/j/z;Landroid/view/View;)V
    .locals 0

    iput-object p2, p0, Lb/i/j/w$b;->a:Lb/i/j/z;

    iput-object p3, p0, Lb/i/j/w$b;->b:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 0

    iget-object p1, p0, Lb/i/j/w$b;->a:Lb/i/j/z;

    check-cast p1, Lb/b/c/t$c;

    .line 1
    iget-object p1, p1, Lb/b/c/t$c;->a:Lb/b/c/t;

    iget-object p1, p1, Lb/b/c/t;->d:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    return-void
.end method
