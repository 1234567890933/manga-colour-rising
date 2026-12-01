.class public Le/a/a/r$a;
.super Landroidx/recyclerview/widget/RecyclerView$a0;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le/a/a/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public t:Landroidx/cardview/widget/CardView;

.field public u:Landroid/widget/ImageView;

.field public final synthetic v:Le/a/a/r;


# direct methods
.method public constructor <init>(Le/a/a/r;Landroid/view/View;)V
    .locals 1

    iput-object p1, p0, Le/a/a/r$a;->v:Le/a/a/r;

    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$a0;-><init>(Landroid/view/View;)V

    const v0, 0x7f0a0186

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/cardview/widget/CardView;

    iput-object v0, p0, Le/a/a/r$a;->t:Landroidx/cardview/widget/CardView;

    const v0, 0x7f0a0115

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/ImageView;

    iput-object p2, p0, Le/a/a/r$a;->u:Landroid/widget/ImageView;

    iget-object p2, p0, Le/a/a/r$a;->t:Landroidx/cardview/widget/CardView;

    new-instance v0, Le/a/a/r$a$a;

    invoke-direct {v0, p0, p1}, Le/a/a/r$a$a;-><init>(Le/a/a/r$a;Le/a/a/r;)V

    invoke-virtual {p2, v0}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
