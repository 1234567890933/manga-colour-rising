.class public Lc/d/b/b/h/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic b:Lc/d/b/b/h/b;


# direct methods
.method public constructor <init>(Lc/d/b/b/h/b;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/h/a;->b:Lc/d/b/b/h/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    iget-object p1, p0, Lc/d/b/b/h/a;->b:Lc/d/b/b/h/b;

    .line 1
    iget-object p1, p1, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    .line 2
    invoke-virtual {p1}, Landroid/widget/ImageView;->getVisibility()I

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, Lc/d/b/b/h/a;->b:Lc/d/b/b/h/b;

    .line 3
    iget-object p2, p1, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    .line 4
    invoke-virtual {p1}, Lc/d/b/b/h/b;->b()Z

    move-result p3

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p1, Lc/d/b/b/h/b;->q:Lc/d/b/b/e/a;

    const/4 p3, 0x0

    .line 5
    new-instance p4, Landroid/graphics/Rect;

    invoke-direct {p4}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p2, p4}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    invoke-virtual {p1, p4}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    invoke-virtual {p1, p2, p3}, Lc/d/b/b/e/a;->f(Landroid/view/View;Landroid/widget/FrameLayout;)V

    :cond_1
    :goto_0
    return-void
.end method
