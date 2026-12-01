.class public Ltech/maryandrew/mangacolorizer/BookActivity;
.super Lb/b/c/g;
.source ""

# interfaces
.implements Le/a/a/g$c;


# static fields
.field public static F:Z = false


# instance fields
.field public A:Landroidx/cardview/widget/CardView;

.field public B:Landroid/widget/FrameLayout;

.field public C:Lc/d/b/a/a/y/b;

.field public D:Z

.field public E:Landroid/widget/TextView;

.field public o:Le/a/a/q;

.field public p:I

.field public q:Landroid/widget/TextView;

.field public r:Landroid/widget/RelativeLayout;

.field public s:Landroid/widget/RelativeLayout;

.field public t:Landroid/widget/RelativeLayout;

.field public u:Landroid/widget/RelativeLayout;

.field public v:Landroid/widget/ImageView;

.field public w:Landroid/widget/ImageView;

.field public x:Landroid/widget/ImageView;

.field public y:Landroidx/recyclerview/widget/RecyclerView;

.field public z:Le/a/a/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lb/b/c/g;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->D:Z

    return-void
.end method


# virtual methods
.method public c(Ljava/lang/String;)V
    .locals 6

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    .line 1
    iget-object v0, v0, Le/a/a/c;->a:Ljava/lang/String;

    .line 2
    sget-object v1, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const p1, 0x7f120027

    invoke-virtual {p0, p1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void

    :cond_0
    new-instance v1, Ljava/io/File;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0}, Ltech/maryandrew/mangacolorizer/Utils;->e(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "/Comic/"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    .line 4
    iget-object v4, v4, Le/a/a/c;->a:Ljava/lang/String;

    .line 5
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    new-instance v2, Ljava/io/File;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0}, Ltech/maryandrew/mangacolorizer/Utils;->e(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    .line 6
    iput-object p1, v3, Le/a/a/c;->a:Ljava/lang/String;

    .line 7
    invoke-static {p0}, Ltech/maryandrew/mangacolorizer/Utils;->o(Landroid/content/Context;)V

    .line 8
    sget-object v3, Ltech/maryandrew/mangacolorizer/Utils;->e:Ljava/util/Set;

    .line 9
    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-static {}, Ltech/maryandrew/mangacolorizer/Utils;->f()Ltech/maryandrew/mangacolorizer/Utils;

    move-result-object v3

    iget-object v4, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    invoke-virtual {v3, v4, p0}, Ltech/maryandrew/mangacolorizer/Utils;->b(Le/a/a/c;Landroid/content/Context;)Z

    :cond_1
    new-instance v3, Landroid/content/Intent;

    const-class v4, Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-direct {v3, p0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v4, "bookName"

    invoke-virtual {v3, v4, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->p:I

    const-string v4, "cameFrom"

    invoke-virtual {v3, v4, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const/4 p1, 0x1

    const-string v4, "isChanged"

    invoke-virtual {v3, v4, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    const p1, 0x10008000

    invoke-virtual {v3, p1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, v3}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    invoke-static {p0}, Ltech/maryandrew/mangacolorizer/Utils;->g(Landroid/content/Context;)Le/a/a/c;

    move-result-object p1

    .line 10
    iget-object p1, p1, Le/a/a/c;->a:Ljava/lang/String;

    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    invoke-static {p1, p0}, Ltech/maryandrew/mangacolorizer/Utils;->s(Le/a/a/c;Landroid/content/Context;)V

    :cond_2
    invoke-virtual {v1, v2}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    return-void
.end method

.method public onBackPressed()V
    .locals 5

    const/4 v0, 0x1

    .line 1
    sput-boolean v0, Le/a/a/f;->g:Z

    .line 2
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->A:Landroidx/cardview/widget/CardView;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getVisibility()I

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Ltech/maryandrew/mangacolorizer/BookActivity;->z()V

    return-void

    :cond_0
    sget-boolean v0, Ltech/maryandrew/mangacolorizer/BookActivity;->F:Z

    const v1, 0x10008000

    const-string v2, "fragId"

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    sput-boolean v3, Ltech/maryandrew/mangacolorizer/BookActivity;->F:Z

    new-instance v0, Landroid/content/Intent;

    const-class v4, Ltech/maryandrew/mangacolorizer/MainActivity;

    invoke-direct {v0, p0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget v4, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->p:I

    invoke-virtual {v0, v2, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    :cond_1
    iget-boolean v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->D:Z

    if-nez v0, :cond_2

    .line 3
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->g:Landroidx/activity/OnBackPressedDispatcher;

    invoke-virtual {v0}, Landroidx/activity/OnBackPressedDispatcher;->a()V

    goto :goto_0

    .line 4
    :cond_2
    iput-boolean v3, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->D:Z

    new-instance v0, Landroid/content/Intent;

    const-class v3, Ltech/maryandrew/mangacolorizer/MainActivity;

    invoke-direct {v0, p0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget v3, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->p:I

    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 12

    invoke-super {p0, p1}, Lb/m/b/p;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0d001d

    invoke-virtual {p0, p1}, Lb/b/c/g;->setContentView(I)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->D:Z

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    const/high16 v1, -0x80000000

    invoke-virtual {v0, v1}, Landroid/view/Window;->addFlags(I)V

    invoke-virtual {p0}, Lb/b/c/g;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f0600d9

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/view/Window;->setStatusBarColor(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    const v1, 0x7f0600e6

    invoke-virtual {p0, v1}, Landroid/app/Activity;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/view/Window;->setNavigationBarColor(I)V

    invoke-static {p0, p0}, Ltech/maryandrew/mangacolorizer/Utils;->u(Lb/m/b/p;Landroid/content/Context;)V

    const v0, 0x7f0a0069

    .line 1
    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->E:Landroid/widget/TextView;

    const v0, 0x7f0a0053

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->v:Landroid/widget/ImageView;

    const v0, 0x7f0a0068

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->w:Landroid/widget/ImageView;

    const v0, 0x7f0a006a

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->x:Landroid/widget/ImageView;

    const v0, 0x7f0a0232

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->q:Landroid/widget/TextView;

    const v0, 0x7f0a0182

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->y:Landroidx/recyclerview/widget/RecyclerView;

    const v0, 0x7f0a017d

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/cardview/widget/CardView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->A:Landroidx/cardview/widget/CardView;

    const v0, 0x7f0a0052

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->r:Landroid/widget/RelativeLayout;

    const v0, 0x7f0a00bb

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->s:Landroid/widget/RelativeLayout;

    const v0, 0x7f0a017b

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->t:Landroid/widget/RelativeLayout;

    const v0, 0x7f0a00d7

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->u:Landroid/widget/RelativeLayout;

    const-string v0, "context cannot be null"

    .line 2
    invoke-static {p0, v0}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->b:Lc/d/b/a/e/a/at2;

    .line 4
    new-instance v1, Lc/d/b/a/e/a/uc;

    invoke-direct {v1}, Lc/d/b/a/e/a/uc;-><init>()V

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lc/d/b/a/e/a/ys2;

    const-string v3, "ca-app-pub-6227804960857241/6488631279"

    invoke-direct {v2, v0, p0, v3, v1}, Lc/d/b/a/e/a/ys2;-><init>(Lc/d/b/a/e/a/at2;Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/xc;)V

    invoke-virtual {v2, p0, p1}, Lc/d/b/a/e/a/bt2;->d(Landroid/content/Context;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/p;

    .line 6
    new-instance v1, Le/a/a/d;

    invoke-direct {v1, p0}, Le/a/a/d;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V

    .line 7
    :try_start_0
    new-instance v2, Lc/d/b/a/e/a/yf;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/yf;-><init>(Lc/d/b/a/a/y/b$c;)V

    invoke-interface {v0, v2}, Lc/d/b/a/e/a/p;->O2(Lc/d/b/a/e/a/r6;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    const-string v2, "Failed to add google native ad listener"

    invoke-static {v2, v1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 8
    :goto_0
    new-instance v1, Lc/d/b/a/a/r$a;

    invoke-direct {v1}, Lc/d/b/a/a/r$a;-><init>()V

    const/4 v2, 0x1

    .line 9
    iput-boolean v2, v1, Lc/d/b/a/a/r$a;->a:Z

    .line 10
    new-instance v2, Lc/d/b/a/a/r;

    invoke-direct {v2, v1}, Lc/d/b/a/a/r;-><init>(Lc/d/b/a/a/r$a;)V

    const/4 v11, 0x0

    const/4 v8, 0x0

    .line 11
    :try_start_1
    new-instance v1, Lc/d/b/a/e/a/b5;

    new-instance v9, Lc/d/b/a/e/a/d2;

    invoke-direct {v9, v2}, Lc/d/b/a/e/a/d2;-><init>(Lc/d/b/a/a/r;)V

    const/4 v4, 0x4

    const/4 v6, -0x1

    move-object v3, v1

    move v5, v11

    move v7, v11

    move v10, v11

    invoke-direct/range {v3 .. v11}, Lc/d/b/a/e/a/b5;-><init>(IZIZILc/d/b/a/e/a/d2;ZI)V

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/p;->r3(Lc/d/b/a/e/a/b5;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v1

    const-string v2, "Failed to specify native ad options"

    invoke-static {v2, v1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    :goto_1
    new-instance v1, Le/a/a/e;

    invoke-direct {v1, p0}, Le/a/a/e;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V

    .line 13
    :try_start_2
    new-instance v2, Lc/d/b/a/e/a/zr2;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/zr2;-><init>(Lc/d/b/a/a/c;)V

    invoke-interface {v0, v2}, Lc/d/b/a/e/a/p;->C1(Lc/d/b/a/e/a/g;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    :catch_2
    move-exception v1

    const-string v2, "Failed to set AdListener."

    invoke-static {v2, v1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 14
    :goto_2
    sget-object v1, Lc/d/b/a/e/a/gs2;->a:Lc/d/b/a/e/a/gs2;

    :try_start_3
    new-instance v2, Lc/d/b/a/a/d;

    invoke-interface {v0}, Lc/d/b/a/e/a/p;->c()Lc/d/b/a/e/a/m;

    move-result-object v0

    invoke-direct {v2, p0, v0, v1}, Lc/d/b/a/a/d;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/m;Lc/d/b/a/e/a/gs2;)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_3

    :catch_3
    move-exception v0

    const-string v2, "Failed to build AdLoader."

    invoke-static {v2, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Lc/d/b/a/e/a/t1;

    invoke-direct {v0}, Lc/d/b/a/e/a/t1;-><init>()V

    new-instance v2, Lc/d/b/a/a/d;

    .line 15
    new-instance v3, Lc/d/b/a/e/a/s1;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/s1;-><init>(Lc/d/b/a/e/a/t1;)V

    .line 16
    invoke-direct {v2, p0, v3, v1}, Lc/d/b/a/a/d;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/m;Lc/d/b/a/e/a/gs2;)V

    .line 17
    :goto_3
    new-instance v0, Lc/d/b/a/e/a/g1;

    invoke-direct {v0}, Lc/d/b/a/e/a/g1;-><init>()V

    .line 18
    iget-object v1, v0, Lc/d/b/a/e/a/g1;->d:Ljava/util/HashSet;

    const-string v3, "B3EEABB8EE11C2BE770B684D95219ECB"

    invoke-virtual {v1, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 19
    new-instance v1, Lc/d/b/a/e/a/h1;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/h1;-><init>(Lc/d/b/a/e/a/g1;)V

    .line 20
    :try_start_4
    iget-object v0, v2, Lc/d/b/a/a/d;->c:Lc/d/b/a/e/a/m;

    iget-object v3, v2, Lc/d/b/a/a/d;->a:Lc/d/b/a/e/a/gs2;

    iget-object v2, v2, Lc/d/b/a/a/d;->b:Landroid/content/Context;

    invoke-virtual {v3, v2, v1}, Lc/d/b/a/e/a/gs2;->a(Landroid/content/Context;Lc/d/b/a/e/a/h1;)Lc/d/b/a/e/a/ds2;

    move-result-object v1

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/m;->T(Lc/d/b/a/e/a/ds2;)V
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_4

    goto :goto_4

    :catch_4
    move-exception v0

    const-string v1, "Failed to load ad."

    invoke-static {v1, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    :goto_4
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    if-eqz v0, :cond_1

    const-string v1, "bookName"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, -0x1

    const-string v3, "cameFrom"

    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v2

    iput v2, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->p:I

    const-string v2, "isChanged"

    invoke-virtual {v0, v2, p1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p1

    iput-boolean p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->D:Z

    const-string p1, ""

    if-eq v1, p1, :cond_0

    new-instance p1, Le/a/a/c;

    invoke-direct {p1, v1}, Le/a/a/c;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    :cond_0
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    if-eqz p1, :cond_1

    new-instance v0, Ljava/io/File;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0}, Ltech/maryandrew/mangacolorizer/Utils;->e(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "/Comic/"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    .line 22
    iget-object v2, v2, Le/a/a/c;->a:Ljava/lang/String;

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 24
    iput-object v0, p1, Le/a/a/c;->c:Ljava/io/File;

    .line 25
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    .line 26
    iget-object v0, p1, Le/a/a/c;->c:Ljava/io/File;

    .line 27
    invoke-virtual {v0}, Ljava/io/File;->list()[Ljava/lang/String;

    move-result-object v0

    array-length v0, v0

    .line 28
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    .line 30
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->E:Landroid/widget/TextView;

    .line 31
    iget-object p1, p1, Le/a/a/c;->a:Ljava/lang/String;

    .line 32
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    invoke-virtual {p0, p1}, Ltech/maryandrew/mangacolorizer/BookActivity;->y(Le/a/a/c;)V

    :cond_1
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    .line 34
    iget-object p1, p1, Le/a/a/c;->a:Ljava/lang/String;

    .line 35
    new-instance v0, Ljava/util/Date;

    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-static {p0, p1, v0}, Ltech/maryandrew/mangacolorizer/Utils;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Long;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->y:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/BookActivity$b;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/BookActivity$b;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->y:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/BookActivity$c;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/BookActivity$c;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->u:Landroid/widget/RelativeLayout;

    new-instance v0, Ltech/maryandrew/mangacolorizer/BookActivity$d;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/BookActivity$d;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->t:Landroid/widget/RelativeLayout;

    new-instance v0, Ltech/maryandrew/mangacolorizer/BookActivity$e;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/BookActivity$e;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->s:Landroid/widget/RelativeLayout;

    new-instance v0, Ltech/maryandrew/mangacolorizer/BookActivity$f;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/BookActivity$f;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance p1, Landroid/os/Handler;

    invoke-virtual {p0}, Landroid/app/Activity;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Ltech/maryandrew/mangacolorizer/BookActivity$g;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/BookActivity$g;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V

    const-wide/16 v1, 0x64

    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->w:Landroid/widget/ImageView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/BookActivity$h;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/BookActivity$h;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {p0}, Ltech/maryandrew/mangacolorizer/BookActivity;->z()V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->x:Landroid/widget/ImageView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/BookActivity$i;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/BookActivity$i;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public final y(Le/a/a/c;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SetTextI18n"
        }
    .end annotation

    .line 1
    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->e:Ljava/util/Set;

    .line 2
    iget-object v1, p1, Le/a/a/c;->a:Ljava/lang/String;

    .line 3
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->v:Landroid/widget/ImageView;

    const v1, 0x7f0800b2

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->q:Landroid/widget/TextView;

    const v1, 0x7f120004

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->r:Landroid/widget/RelativeLayout;

    new-instance v1, Ltech/maryandrew/mangacolorizer/BookActivity$j;

    invoke-direct {v1, p0, p1}, Ltech/maryandrew/mangacolorizer/BookActivity$j;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity;Le/a/a/c;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->q:Landroid/widget/TextView;

    const v1, 0x7f120002

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->v:Landroid/widget/ImageView;

    const v1, 0x7f0800b1

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->r:Landroid/widget/RelativeLayout;

    new-instance v1, Ltech/maryandrew/mangacolorizer/BookActivity$a;

    invoke-direct {v1, p0, p1}, Ltech/maryandrew/mangacolorizer/BookActivity$a;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity;Le/a/a/c;)V

    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public final z()V
    .locals 2

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->A:Landroidx/cardview/widget/CardView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setVisibility(I)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity;->x:Landroid/widget/ImageView;

    const v1, 0x7f08007e

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    return-void
.end method
