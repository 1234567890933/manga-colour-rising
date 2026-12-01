.class public Le/a/a/t;
.super Lb/m/b/m;
.source ""


# static fields
.field public static final synthetic Y:I


# instance fields
.field public U:Landroid/widget/EditText;

.field public V:Landroidx/recyclerview/widget/RecyclerView;

.field public W:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Le/a/a/c;",
            ">;"
        }
    .end annotation
.end field

.field public X:Le/a/a/f;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb/m/b/m;-><init>()V

    return-void
.end method


# virtual methods
.method public M(Landroid/os/Bundle;)V
    .locals 1

    invoke-super {p0, p1}, Lb/m/b/m;->M(Landroid/os/Bundle;)V

    .line 1
    iget-object p1, p0, Lb/m/b/m;->g:Landroid/os/Bundle;

    if-eqz p1, :cond_0

    const-string v0, "param1"

    .line 2
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 3
    iget-object p1, p0, Lb/m/b/m;->g:Landroid/os/Bundle;

    const-string v0, "param2"

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    :cond_0
    return-void
.end method

.method public P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    const p3, 0x7f0d003b

    const/4 v0, 0x0

    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0}, Lb/m/b/m;->g()Lb/m/b/p;

    move-result-object p2

    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p2

    const/high16 p3, -0x80000000

    invoke-virtual {p2, p3}, Landroid/view/Window;->addFlags(I)V

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p3

    const v0, 0x7f0600ea

    .line 1
    sget-object v1, Lb/i/c/a;->a:Ljava/lang/Object;

    invoke-static {p3, v0}, Lb/i/c/a$d;->a(Landroid/content/Context;I)I

    move-result p3

    .line 2
    invoke-virtual {p2, p3}, Landroid/view/Window;->setStatusBarColor(I)V

    const p2, 0x7f0a01be

    .line 3
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/EditText;

    iput-object p2, p0, Le/a/a/t;->U:Landroid/widget/EditText;

    const p2, 0x7f0a01bd

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    iput-object p2, p0, Le/a/a/t;->V:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    sget-object p2, Ltech/maryandrew/mangacolorizer/Utils;->g:Ljava/util/ArrayList;

    .line 5
    iput-object p2, p0, Le/a/a/t;->W:Ljava/util/ArrayList;

    new-instance p2, Le/a/a/f;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p3

    const/4 v0, 0x3

    invoke-direct {p2, p3, v0}, Le/a/a/f;-><init>(Landroid/content/Context;I)V

    iput-object p2, p0, Le/a/a/t;->X:Le/a/a/f;

    iget-object p3, p0, Le/a/a/t;->W:Ljava/util/ArrayList;

    invoke-virtual {p2, p3}, Le/a/a/f;->e(Ljava/util/ArrayList;)V

    iget-object p2, p0, Le/a/a/t;->V:Landroidx/recyclerview/widget/RecyclerView;

    iget-object p3, p0, Le/a/a/t;->X:Le/a/a/f;

    invoke-virtual {p2, p3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    iget-object p2, p0, Le/a/a/t;->V:Landroidx/recyclerview/widget/RecyclerView;

    new-instance p3, Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x2

    invoke-direct {p3, v0, v1}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    invoke-virtual {p2, p3}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$m;)V

    iget-object p2, p0, Le/a/a/t;->U:Landroid/widget/EditText;

    new-instance p3, Le/a/a/t$a;

    invoke-direct {p3, p0}, Le/a/a/t$a;-><init>(Le/a/a/t;)V

    invoke-virtual {p2, p3}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    return-object p1
.end method
