.class public Lc/d/b/b/t/h$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/b/b/t/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/b/t/h;


# direct methods
.method public constructor <init>(Lc/d/b/b/t/h;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/t/h$a;->a:Lc/d/b/b/t/h;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/b/t/h$a;->a:Lc/d/b/b/t/h;

    iget-object v1, v0, Lc/d/b/b/t/h;->c:Landroid/animation/ValueAnimator;

    if-ne v1, p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, v0, Lc/d/b/b/t/h;->c:Landroid/animation/ValueAnimator;

    :cond_0
    return-void
.end method
