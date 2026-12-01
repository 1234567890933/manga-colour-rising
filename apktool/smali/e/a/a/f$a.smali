.class public Le/a/a/f$a;
.super Landroidx/recyclerview/widget/RecyclerView$a0;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le/a/a/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public t:Landroidx/cardview/widget/CardView;

.field public u:Landroid/widget/ImageView;

.field public v:Landroid/widget/TextView;

.field public w:Landroid/widget/TextView;

.field public final synthetic x:Le/a/a/f;


# direct methods
.method public constructor <init>(Le/a/a/f;Landroid/view/View;)V
    .locals 1

    iput-object p1, p0, Le/a/a/f$a;->x:Le/a/a/f;

    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$a0;-><init>(Landroid/view/View;)V

    const v0, 0x7f0a0008

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/cardview/widget/CardView;

    iput-object v0, p0, Le/a/a/f$a;->t:Landroidx/cardview/widget/CardView;

    const v0, 0x7f0a0116

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Le/a/a/f$a;->u:Landroid/widget/ImageView;

    const v0, 0x7f0a0234

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Le/a/a/f$a;->v:Landroid/widget/TextView;

    const v0, 0x7f0a0248

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/TextView;

    iput-object p2, p0, Le/a/a/f$a;->w:Landroid/widget/TextView;

    iget-object p2, p0, Le/a/a/f$a;->t:Landroidx/cardview/widget/CardView;

    new-instance v0, Le/a/a/f$a$a;

    invoke-direct {v0, p0, p1}, Le/a/a/f$a$a;-><init>(Le/a/a/f$a;Le/a/a/f;)V

    invoke-virtual {p2, v0}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
