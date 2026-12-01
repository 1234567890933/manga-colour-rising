.class public Le/a/a/l;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic b:Le/a/a/j;


# direct methods
.method public constructor <init>(Le/a/a/j;)V
    .locals 0

    iput-object p1, p0, Le/a/a/l;->b:Le/a/a/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    iget-object p1, p0, Le/a/a/l;->b:Le/a/a/j;

    iget-object p1, p1, Le/a/a/j;->W:Landroid/widget/RelativeLayout;

    invoke-virtual {p1}, Landroid/widget/RelativeLayout;->getVisibility()I

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Le/a/a/l;->b:Le/a/a/j;

    .line 1
    invoke-virtual {p1}, Le/a/a/j;->y0()V

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
