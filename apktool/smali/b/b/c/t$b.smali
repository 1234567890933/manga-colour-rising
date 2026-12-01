.class public Lb/b/c/t$b;
.super Lb/i/j/y;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/b/c/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb/b/c/t;


# direct methods
.method public constructor <init>(Lb/b/c/t;)V
    .locals 0

    iput-object p1, p0, Lb/b/c/t$b;->a:Lb/b/c/t;

    invoke-direct {p0}, Lb/i/j/y;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lb/b/c/t$b;->a:Lb/b/c/t;

    const/4 v0, 0x0

    iput-object v0, p1, Lb/b/c/t;->t:Lb/b/h/g;

    iget-object p1, p1, Lb/b/c/t;->d:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->requestLayout()V

    return-void
.end method
